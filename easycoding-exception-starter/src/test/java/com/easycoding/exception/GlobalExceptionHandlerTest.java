package com.easycoding.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.Test;
import org.springframework.context.support.StaticMessageSource;
import org.springframework.http.ResponseEntity;

import java.lang.reflect.Proxy;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class GlobalExceptionHandlerTest {

    private static HttpServletRequest mockRequest(String uri) {
        return mockRequest(uri, null);
    }

    private static HttpServletRequest mockRequest(String uri, String acceptLanguage) {
        return (HttpServletRequest) Proxy.newProxyInstance(
                HttpServletRequest.class.getClassLoader(),
                new Class<?>[]{HttpServletRequest.class},
                (proxy, method, args) -> {
                    if ("getRequestURI".equals(method.getName())) {
                        return uri;
                    }
                    if ("getHeader".equals(method.getName()) && args != null && args.length == 1
                            && "Accept-Language".equalsIgnoreCase(String.valueOf(args[0]))) {
                        return acceptLanguage;
                    }
                    return null;
                }
        );
    }

    @Test
    void shouldHandleBusinessExceptionWithCustomHttpStatusInChinese() {
        GlobalExceptionHandler handler = new GlobalExceptionHandler(new ExceptionProperties());
        BusinessException ex = new BusinessException(OrderErrorCode.ORDER_NOT_FOUND);

        ResponseEntity<ErrorResponse> response = handler.handleBusiness(ex, mockRequest("/orders/1", "zh-CN"));

        assertEquals(404, response.getStatusCode().value());
        ErrorResponse body = response.getBody();
        assertNotNull(body);
        assertEquals(ErrorType.BUSINESS, body.type());
        assertEquals("ORDER_404", body.code());
        assertEquals("订单不存在", body.message());
        assertEquals("/orders/1", body.path());
    }

    @Test
    void shouldHandleBusinessExceptionInEnglishAndJapanese() {
        GlobalExceptionHandler handler = new GlobalExceptionHandler(new ExceptionProperties());
        BusinessException ex = new BusinessException(OrderErrorCode.ORDER_NOT_FOUND);

        ResponseEntity<ErrorResponse> enResp = handler.handleBusiness(ex, mockRequest("/orders/1", "en-US,en;q=0.9"));
        assertNotNull(enResp.getBody());
        assertEquals("Order not found", enResp.getBody().message());

        ResponseEntity<ErrorResponse> jaResp = handler.handleBusiness(ex, mockRequest("/orders/1", "ja-JP,ja;q=0.9"));
        assertNotNull(jaResp.getBody());
        assertEquals("注文が見つかりません", jaResp.getBody().message());
    }

    @Test
    void shouldHandleLegacyBizExceptionAsBusinessException() {
        GlobalExceptionHandler handler = new GlobalExceptionHandler(new ExceptionProperties());
        @SuppressWarnings("deprecation")
        BizException ex = new BizException(OrderErrorCode.STOCK_NOT_ENOUGH, "商品 SKU-1001 库存不足");

        ResponseEntity<ErrorResponse> response = handler.handleBusiness(ex, mockRequest("/orders/2", "en"));

        assertEquals(409, response.getStatusCode().value());
        ErrorResponse body = response.getBody();
        assertNotNull(body);
        assertEquals(ErrorType.BUSINESS, body.type());
        assertEquals("ORDER_409", body.code());
        assertEquals("商品 SKU-1001 库存不足", body.message());
    }

    @Test
    void shouldMaskSystemExceptionMessageInZhEnJaByDefault() {
        GlobalExceptionHandler handler = new GlobalExceptionHandler(new ExceptionProperties());
        SystemException ex = new SystemException(SystemErrorCode.REMOTE_CALL_ERROR, "Redis connection refused");

        ResponseEntity<ErrorResponse> zhResp = handler.handleSystem(ex, mockRequest("/orders/3", "zh-CN"));
        assertEquals(502, zhResp.getStatusCode().value());
        assertNotNull(zhResp.getBody());
        assertEquals(ErrorType.SYSTEM, zhResp.getBody().type());
        assertEquals("SYS_502", zhResp.getBody().code());
        assertEquals("系统繁忙，请稍后重试", zhResp.getBody().message());

        ResponseEntity<ErrorResponse> enResp = handler.handleSystem(ex, mockRequest("/orders/3", "en-US"));
        assertNotNull(enResp.getBody());
        assertEquals("System is busy, please try again later", enResp.getBody().message());

        ResponseEntity<ErrorResponse> jaResp = handler.handleSystem(ex, mockRequest("/orders/3", "ja"));
        assertNotNull(jaResp.getBody());
        assertEquals("システムが混雑しています。しばらくしてからもう一度お試しください", jaResp.getBody().message());
    }

    @Test
    void shouldExposeLocalizedSystemExceptionMessageWhenConfigured() {
        ExceptionProperties props = new ExceptionProperties();
        props.setExposeInternalMessage(true);
        GlobalExceptionHandler handler = new GlobalExceptionHandler(props);
        SystemException ex = new SystemException(SystemErrorCode.REMOTE_CALL_ERROR);

        ResponseEntity<ErrorResponse> enResp = handler.handleSystem(ex, mockRequest("/orders/4", "en"));
        assertEquals(502, enResp.getStatusCode().value());
        assertNotNull(enResp.getBody());
        assertEquals("Downstream service call failed", enResp.getBody().message());

        ResponseEntity<ErrorResponse> jaResp = handler.handleSystem(ex, mockRequest("/orders/4", "ja"));
        assertNotNull(jaResp.getBody());
        assertEquals("下流サービスの呼び出しに失敗しました", jaResp.getBody().message());
    }

    @Test
    void shouldSupportApplicationMessageSourceOverrideAndParameterizedArgs() {
        StaticMessageSource appMessageSource = new StaticMessageSource();
        appMessageSource.addMessage("error.ORDER_409", Locale.SIMPLIFIED_CHINESE, "商品 {0} 库存不足");
        appMessageSource.addMessage("error.ORDER_409", Locale.ENGLISH, "Insufficient stock for {0}");
        appMessageSource.addMessage("error.ORDER_409", Locale.JAPANESE, "商品 {0} の在庫が不足しています");

        ExceptionProperties props = new ExceptionProperties();
        ErrorMessageResolver resolver = new ErrorMessageResolver(appMessageSource, props);
        GlobalExceptionHandler handler = new GlobalExceptionHandler(props, resolver);
        BusinessException ex = BusinessException.of(OrderErrorCode.STOCK_NOT_ENOUGH, "SKU-1001");

        assertEquals("商品 SKU-1001 库存不足",
                handler.handleBusiness(ex, mockRequest("/orders/6", "zh-CN")).getBody().message());
        assertEquals("Insufficient stock for SKU-1001",
                handler.handleBusiness(ex, mockRequest("/orders/6", "en")).getBody().message());
        assertEquals("商品 SKU-1001 の在庫が不足しています",
                handler.handleBusiness(ex, mockRequest("/orders/6", "ja")).getBody().message());
    }

    @Test
    void shouldHandleUnknownExceptionAsLocalizedSystemError() {
        GlobalExceptionHandler handler = new GlobalExceptionHandler(new ExceptionProperties());

        ResponseEntity<ErrorResponse> jaResp = handler.handleUnknown(
                new NullPointerException("boom"), mockRequest("/orders/5", "ja-JP"));

        assertEquals(500, jaResp.getStatusCode().value());
        ErrorResponse body = jaResp.getBody();
        assertNotNull(body);
        assertEquals(ErrorType.SYSTEM, body.type());
        assertEquals("SYS_500", body.code());
        assertEquals("システムが混雑しています。しばらくしてからもう一度お試しください", body.message());
    }
}
