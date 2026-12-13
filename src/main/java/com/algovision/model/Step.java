package com.algovision.model;

public record Step(StepType type, int a, int b) {

  public static Step swap(int i, int j) {
    return new Step(StepType.SWAP, i, j);
  }
}