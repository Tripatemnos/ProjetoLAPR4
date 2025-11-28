package eapli.shodrone.dsl.lang.figure.concept.group;

import eapli.shodrone.dsl.lang.figure.concept.Group;

import java.util.ArrayList;
import java.util.List;

public class BeforeGroup extends Group {

    private List<GenericGroup> innerGroups = new ArrayList<>();

    public BeforeGroup() {
        innerGroups.add(new FreeGroup());
        this.methodChains = innerGroups.get(innerGroups.size()-1).getMethodChains();
    }

    public void nextGroup(GenericGroup group) {
        this.methodChains = group.getMethodChains();
        this.innerGroups.add(group);
    }

    @Override
    public String header() {
        return "Before";
    }

}
