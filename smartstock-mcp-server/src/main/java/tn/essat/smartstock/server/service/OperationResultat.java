package tn.essat.smartstock.server.service;

public record OperationResultat(
    boolean succes,
    String message) {
  public static OperationResultat ok(String message) {
    return new OperationResultat(true, message);
  }

  public static OperationResultat erreur(String message) {
    return new OperationResultat(false, message);
  }

}
