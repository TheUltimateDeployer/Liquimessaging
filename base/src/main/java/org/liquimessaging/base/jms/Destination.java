package org.liquimessaging.base.jms;

import jakarta.jms.MessageProducer;

public abstract class Destination {
	public abstract MessageProducer createProducer();
}
