package jaugeNaturel;

import java.math.BigInteger;

public class JaugeDistance {
	
  private BigInteger ecartAuMin;
  private BigInteger ecartAuMax;

  public JaugeDistance(long vigieMin, long vigieMax, long depart) {
	  
    BigInteger niveau = BigInteger.valueOf(depart);
    ecartAuMin = niveau.subtract(BigInteger.valueOf(vigieMin));
    ecartAuMax = niveau.subtract(BigInteger.valueOf(vigieMax));
  }

  public boolean estRouge() {
    return ecartAuMax.signum() >= 0;
  }

  public boolean estVert() {
    return !estBleu() && !estRouge();
  }

  public boolean estBleu() {
    return ecartAuMin.signum() <= 0;
  }

  public void incrementer() {
    ecartAuMin = ecartAuMin.add(BigInteger.ONE);
    ecartAuMax = ecartAuMax.add(BigInteger.ONE);
  }

  public void decrementer() {
    ecartAuMin = ecartAuMin.subtract(BigInteger.ONE);
    ecartAuMax = ecartAuMax.subtract(BigInteger.ONE);
  }

  @Override
  public String toString() {
    return "<écart min=" + ecartAuMin + ", écart max=" + ecartAuMax + ">";
  }
}
