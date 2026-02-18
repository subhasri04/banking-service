package in.gopal.interceptors;

import java.time.Instant;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class UserLoggingInterceptor implements HandlerInterceptor {

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {

		log.info("UserLoggingInterceptor: Pre Handle method is Calling - LOGGED");

		Long startTime = System.currentTimeMillis();
		request.setAttribute("startTime", startTime);

		log.info("Request URL: " + request.getRequestURL().toString() + " Request Method: " + request.getMethod()
				+ "remote Address: " + request.getRemoteAddr() + "Epoch Time: " + Instant.ofEpochMilli(startTime));
		return true;
	}

	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			org.springframework.web.servlet.ModelAndView modelAndView) throws Exception {

		log.info("UserLoggingInterceptor: Post Handle method is Calling - LOGGED");
		
		Long startTime = (Long) request.getAttribute("startTime");
		Long endTime = System.currentTimeMillis();
		Long duration = endTime - startTime;
		log.info("Request URL: " + request.getRequestURL().toString() + " Time Taken: " + (endTime - startTime)
				+ " ms" + "Epoch Time: " + Instant.ofEpochMilli(endTime) + " Duration: " + duration + " ms");
	}

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
			Exception exception) throws Exception {

		log.info("UserLoggingInterceptor: Request and Response is completed - LOGGED");
		
		if (exception != null) {
			log.error("Exception occurred: " + exception.getMessage());
		}
	}
}
