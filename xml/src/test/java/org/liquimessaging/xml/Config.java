package org.liquimessaging.xml;

import jakarta.jms.ConnectionFactory;

import org.apache.activemq.broker.BrokerService;
import org.apache.activemq.ActiveMQConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.connection.CachingConnectionFactory;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

@Configuration
@ComponentScan("org.liquimessaging")
public class Config {

	static {
        BrokerService brokerService = new BrokerService();
        try {
			brokerService.addConnector("tcp://localhost:61616");
	        brokerService.setDataDirectory("build/activemq-data");
	        brokerService.setEnableStatistics(true);
	        brokerService.setPersistent(true);
	        brokerService.start();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	@Bean
	public Jaxb2Marshaller getMarshaller() {
		Jaxb2Marshaller jaxbM = new Jaxb2Marshaller();
		jaxbM.setPackagesToScan("org.liquimessaging.config", "org.liquimessaging.base.jms");
		return jaxbM;
	}
	
	@Bean
	public ConnectionFactory getAmqFactory() throws Exception {
		return new ActiveMQConnectionFactory("tcp://localhost:61616");
	}
	
	@Bean
	public CachingConnectionFactory getCachingFactory() throws Exception {
		return new CachingConnectionFactory(getAmqFactory());
	}
}
