
package com.example.Employee.Management.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.Components;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

	@Bean
	public OpenAPI customOpenAPI() {
		 String secName = "basicAuth";

		return new OpenAPI().addSecurityItem(new SecurityRequirement().addList(secName))
				.components(new Components().addSecuritySchemes(secName,
						new SecurityScheme().name(secName).type(SecurityScheme.Type.HTTP).scheme("basic")));
			
	}
}