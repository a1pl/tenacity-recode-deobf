package net.optifine.shaders;

import java.util.ArrayDeque;
import java.util.Deque;

public class ProgramStack {
    private Deque<Program> stack = new ArrayDeque<>();

    public void push(Program par0) {
        this.stack.addLast(par0);
        if (this.stack.size() > 100) {
            throw new RuntimeException("Program stack overflow: " + this.stack.size());
        }
    }

    public Program pop() {
        if (this.stack.isEmpty()) {
            throw new RuntimeException("Program stack empty");
        } else {
            return this.stack.pollLast();
        }
    }
}
