package org.liquimessaging.config;

import java.util.Iterator;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class ChangeSetProcessor {
	
	
	
	public void process(LiquiMessaging lm)  {
		List<ChangeSet> allChangeSets = resolveImports(lm);
		detectNonExecutedChangesSets(allChangeSets);
	}


	
	private List<ChangeSet> resolveImports(LiquiMessaging lm) {
		// TODO resolve lm.getImports(); only the inline change sets are returned so far
		return lm.getChangeSets() == null ? List.of() : lm.getChangeSets();
	}

	private void detectNonExecutedChangesSets(List<ChangeSet> changeSets) {
		// TODO not implemented yet
	}



	public void execute(List<ChangeSet> changeSets) throws ChangeException{
		for (Iterator<ChangeSet> iterator = changeSets.iterator(); iterator.hasNext();) {
			ChangeSet changeSet = (ChangeSet) iterator.next();
			changeSet.execute();
		}
	}
	
}
