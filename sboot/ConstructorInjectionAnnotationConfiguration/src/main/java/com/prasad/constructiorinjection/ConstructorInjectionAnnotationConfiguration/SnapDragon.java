package com.prasad.constructiorinjection.ConstructorInjectionAnnotationConfiguration;

//import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary
public class SnapDragon implements Processor{

	@Override
	public void processorName() {
		System.out.println("SnapDragon 735 g Gaming Ultra");
	}

}
