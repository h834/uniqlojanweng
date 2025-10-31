package jh;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Objects;

/* compiled from: JsonPrimitive.java */
/* loaded from: classes2.dex */
public final class p extends m {

    /* renamed from: a, reason: collision with root package name */
    public final Serializable f18058a;

    public p(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f18058a = bool;
    }

    public static boolean l(p pVar) {
        Serializable serializable = pVar.f18058a;
        if (serializable instanceof Number) {
            Number number = (Number) serializable;
            if ((number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        Serializable serializable = this.f18058a;
        Serializable serializable2 = pVar.f18058a;
        if (serializable == null) {
            if (serializable2 == null) {
                return true;
            }
            return false;
        }
        if (l(this) && l(pVar)) {
            if (j().longValue() == pVar.j().longValue()) {
                return true;
            }
            return false;
        }
        if ((serializable instanceof Number) && (serializable2 instanceof Number)) {
            double doubleValue = j().doubleValue();
            double doubleValue2 = pVar.j().doubleValue();
            if (doubleValue == doubleValue2) {
                return true;
            }
            if (Double.isNaN(doubleValue) && Double.isNaN(doubleValue2)) {
                return true;
            }
            return false;
        }
        return serializable.equals(serializable2);
    }

    @Override // jh.m
    public final String h() {
        Serializable serializable = this.f18058a;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return j().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: " + serializable.getClass());
    }

    public final int hashCode() {
        long doubleToLongBits;
        Serializable serializable = this.f18058a;
        if (serializable == null) {
            return 31;
        }
        if (l(this)) {
            doubleToLongBits = j().longValue();
        } else if (serializable instanceof Number) {
            doubleToLongBits = Double.doubleToLongBits(j().doubleValue());
        } else {
            return serializable.hashCode();
        }
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    public final boolean i() {
        Serializable serializable = this.f18058a;
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).booleanValue();
        }
        return Boolean.parseBoolean(h());
    }

    public final Number j() {
        Serializable serializable = this.f18058a;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new lh.k((String) serializable);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public p(Number number) {
        Objects.requireNonNull(number);
        this.f18058a = number;
    }

    public p(String str) {
        Objects.requireNonNull(str);
        this.f18058a = str;
    }
}
