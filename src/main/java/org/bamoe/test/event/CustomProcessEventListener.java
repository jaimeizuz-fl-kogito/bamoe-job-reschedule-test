package org.bamoe.test.events;

import java.util.Map;

import org.jbpm.workflow.core.node.ActionNode;
import org.kie.api.event.process.ProcessNodeLeftEvent;
import org.kie.api.event.process.ProcessNodeTriggeredEvent;
import org.kie.kogito.internal.process.event.DefaultKogitoProcessEventListener;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CustomProcessEventListener  extends DefaultKogitoProcessEventListener {

    @Override
    public void afterNodeTriggered(ProcessNodeTriggeredEvent event) {
        // TODO Auto-generated method stub
        super.afterNodeTriggered(event);
        System.out.println("afterNodeLeft NODE + " + event.getNodeInstance().getNode().getNodeType().name());
        System.out.println("afterNodeLeft NODE CLASS + " + event.getNodeInstance().getNode().getClass().getName());
        System.out.println("afterNodeLeft NODE INSTANCE CLASS + " + event.getNodeInstance().getClass().getName());

        if((event.getNodeInstance().getNode().getNodeType().name()).equals("WORKITEM_TASK") ) {
            //Map<String, String> inputs = ((ActionNode)((org.jbpm.workflow.instance.node.ActionNodeInstance)event.getNodeInstance()).getNode()).getInMappings();

            Map<String, Object> inputs = ((org.jbpm.workflow.instance.node.WorkItemNodeInstance)event.getNodeInstance()).getWorkItem().getParameters();


            System.out.println("afterNodeTriggered WORKITEM INPUTS: ");
            for (String inputParam : inputs.keySet()) {
                System.out.println("                INPUT NAME: " + inputParam);
                System.out.println("                INPUT VALUE: " + inputs.get(inputParam));
            }
        }
    }

    @Override
    public void afterNodeLeft(ProcessNodeLeftEvent event) {
        // TODO Auto-generated method stub
        super.afterNodeLeft(event);
        System.out.println("afterNodeLeft NODE + " + event.getNodeInstance().getNode().getNodeType().name());
        System.out.println("afterNodeLeft NODE CLASS + " + event.getNodeInstance().getNode().getClass().getName());
        System.out.println("afterNodeLeft NODE INSTANCE CLASS + " + event.getNodeInstance().getClass().getName());
        

        if((event.getNodeInstance().getNode().getNodeType().name()).equals("CATCH_EVENT") ) {

            String varName = ((org.jbpm.workflow.instance.node.EventNodeInstance)event.getNodeInstance()).getEventNode().getInputVariableName();
            //String varValue = ((org.jbpm.workflow.instance.node.EventNodeInstance)event.getNodeInstance()).getEventNode().getOutMapping(varName);
            String varValue = ((org.jbpm.workflow.instance.node.EventNodeInstance)event.getNodeInstance()).getVariable(varName).toString();

            System.out.println("afterNodeLeft NODE CATCH EVENT WITH VARNAME " + varName);
            System.out.println("afterNodeLeft NODE CATCH EVENT WITH VARCLASS " + 
                ((org.jbpm.workflow.instance.node.EventNodeInstance)event.getNodeInstance()).getVariable(varName).getClass().getName());
            System.out.println("afterNodeLeft NODE CATCH EVENT WITH VARVALUE " + varValue);
        }


        if((event.getNodeInstance().getNode().getNodeType().name()).equals("WORKITEM_TASK") ) {
            //Map<String, String> inputs = ((ActionNode)((org.jbpm.workflow.instance.node.ActionNodeInstance)event.getNodeInstance()).getNode()).getInMappings();

            Map<String, Object> outputs = ((org.jbpm.workflow.instance.node.WorkItemNodeInstance)event.getNodeInstance()).getWorkItem().getResults();


            System.out.println("afterNodeLeft WORKITEM OUTPUTS: ");
            for (String outputParam : outputs.keySet()) {
                System.out.println("                OUTPUT NAME: " + outputParam);
                System.out.println("                OUTPUT VALUE: " + outputs.get(outputParam));
            }
        }
    }
}

