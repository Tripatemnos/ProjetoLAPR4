package eapli.shodrone.dsl.lang.figure.concept;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@NoArgsConstructor
@Getter
public abstract class Group {

    protected Map<Variable, List<Method>> methodChains = new LinkedHashMap<>();

    public void addMethod(Variable variable, Method method) {
        methodChains.computeIfAbsent(variable, k -> new ArrayList<>()).add(method);
    }

    public abstract String header();

    public String debugString() {
        StringBuilder sb = new StringBuilder();
        sb.append(header()).append("[").append("\n");
        for (Map.Entry<Variable, List<Method>> entry : this.methodChains.entrySet()) {
            sb.append("\t").append("Variable: ").append(entry.getKey()).append("\n");
            sb.append("\t").append("Methods: ").append(entry.getValue().stream().map(Method::name).toList()).append("\n");
        }
        return sb.append("]\n").toString();
    }

    public boolean isEmpty() {
        return methodChains.isEmpty();
    }
}
