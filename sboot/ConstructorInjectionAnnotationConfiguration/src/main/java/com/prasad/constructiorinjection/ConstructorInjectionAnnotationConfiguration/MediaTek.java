package com.prasad.constructiorinjection.ConstructorInjectionAnnotationConfiguration;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class MediaTek implements Processor{

	@Override
	public void processorName() {
		System.out.println("World Second Class Processor");
	}

}
