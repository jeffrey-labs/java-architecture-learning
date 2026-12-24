package com.easycoding.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.MessageSource;
import org.springframework.context.NoSuchMessageException;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Internationalized exception message resolver supporting multiple locales (zh, en, ja, etc.).
 * <p>Resolves messages from the application's {@link MessageSource} first, falling back to the starter's built-in bundles.</p>
 */
public class ErrorMessageResolver {
    public static final String DEFAULT_BASENAME = "i18n/easycoding-exception-messages";
    public static final String SYSTEM_DEFAULT_KEY = "error.SYSTEM_DEFAULT";
    public static final String VALIDATION_ERROR_KEY = "error.VALIDATION_ERROR";

    private final MessageSource applicationMessageSource;
    private final ResourceBundleMessageSource builtinMessageSource;
    private final ExceptionProperties properties;

    public ErrorMessageResolver(ExceptionProperties properties) {
        this(null, properties);
    }

    public ErrorMessageResolver(MessageSource applicationMessageSource, ExceptionProperties properties) {
        this.applicationMessageSource = applicationMessageSource;
        this.properties = properties;
        this.builtinMessageSource = createBuiltinMessageSource(properties);
    }

    private ResourceBundleMessageSource createBuiltinMessageSource(ExceptionProperties props) {
        ResourceBundleMessageSource source = new ResourceBundleMessageSource();
        List<String> basenames = new ArrayList<>();
        if (props.getMessageBasenames() != null) {
            for (String basename : props.getMessageBasenames()) {
                if (StringUtils.hasText(basename)) {
                    basenames.add(basename.trim());
                }
            }
        }
        basenames.add(DEFAULT_BASENAME);
        source.setBasenames(basenames.toArray(String[]::new));
        source.setDefaultEncoding(StandardCharsets.UTF_8.name());
        source.setFallbackToSystemLocale(false);
        return source;
    }

    public Locale resolveLocale(HttpServletRequest request) {
        if (request != null) {
            String acceptLanguage = request.getHeader("Accept-Language");
            if (StringUtils.hasText(acceptLanguage)) {
                try {
                    List<Locale.LanguageRange> ranges = Locale.LanguageRange.parse(acceptLanguage);
                    if (!ranges.isEmpty()) {
                        return Locale.forLanguageTag(ranges.get(0).getRange());
                    }
                } catch (IllegalArgumentException ignored) {
                    // Ignore malformed Accept-Language header and fall back
                }
            }
            if (request.getLocale() != null) {
                return request.getLocale();
            }
        }
        if (LocaleContextHolder.getLocaleContext() != null) {
            return LocaleContextHolder.getLocale();
        }
        return Locale.forLanguageTag(properties.getDefaultLocale());
    }

    public String resolveExceptionMessage(BaseException ex, Locale locale) {
        if (ex.isCustomMessage()) {
            String raw = ex.getMessage();
            if (StringUtils.hasText(raw)) {
                String translated = lookup(raw, ex.getArgs(), locale);
                if (translated != null) {
                    return translated;
                }
                return raw;
            }
        }
        return resolve(ex.getMessageKey(), ex.getArgs(), ex.getMessage(), locale);
    }

    public String resolveSystemDefaultMessage(Locale locale) {
        return resolve(SYSTEM_DEFAULT_KEY, null, properties.getDefaultSystemMessage(), locale);
    }

    public String resolveValidationDefaultMessage(Locale locale) {
        return resolve(VALIDATION_ERROR_KEY, null, "参数校验失败", locale);
    }

    public String resolve(String key, Object[] args, String defaultMessage, Locale locale) {
        if (StringUtils.hasText(key)) {
            String resolved = lookup(key, args, locale);
            if (resolved != null) {
                return resolved;
            }
        }
        return defaultMessage;
    }

    private String lookup(String key, Object[] args, Locale locale) {
        Locale targetLocale = locale != null ? locale : Locale.forLanguageTag(properties.getDefaultLocale());
        if (applicationMessageSource != null) {
            try {
                return applicationMessageSource.getMessage(key, args, targetLocale);
            } catch (NoSuchMessageException ignored) {
                // Fall back to the built-in message source
            }
        }
        try {
            return builtinMessageSource.getMessage(key, args, targetLocale);
        } catch (NoSuchMessageException ignored) {
            return null;
        }
    }
}
