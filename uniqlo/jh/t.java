package jh;

import com.google.gson.JsonParseException;
import com.google.gson.stream.MalformedJsonException;
import java.math.BigDecimal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ToNumberPolicy.java */
/* loaded from: classes2.dex */
public abstract class t implements u {
    private static final /* synthetic */ t[] $VALUES;
    public static final t BIG_DECIMAL;
    public static final t DOUBLE;
    public static final t LAZILY_PARSED_NUMBER;
    public static final t LONG_OR_DOUBLE;

    /* compiled from: ToNumberPolicy.java */
    /* loaded from: classes2.dex */
    public enum a extends t {
        public a(String str, int i10) {
            super(str, i10, null);
        }

        @Override // jh.t, jh.u
        public Double readNumber(ph.a aVar) {
            return Double.valueOf(aVar.B0());
        }
    }

    static {
        a aVar = new a("DOUBLE", 0);
        DOUBLE = aVar;
        t tVar = new t("LAZILY_PARSED_NUMBER", 1) { // from class: jh.t.b
            {
                a aVar2 = null;
            }

            @Override // jh.t, jh.u
            public Number readNumber(ph.a aVar2) {
                return new lh.k(aVar2.M0());
            }
        };
        LAZILY_PARSED_NUMBER = tVar;
        t tVar2 = new t("LONG_OR_DOUBLE", 2) { // from class: jh.t.c
            {
                a aVar2 = null;
            }

            @Override // jh.t, jh.u
            public Number readNumber(ph.a aVar2) {
                String M0 = aVar2.M0();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(M0));
                    } catch (NumberFormatException unused) {
                        Double valueOf = Double.valueOf(M0);
                        if ((!valueOf.isInfinite() && !valueOf.isNaN()) || aVar2.f27494b) {
                            return valueOf;
                        }
                        throw new MalformedJsonException("JSON forbids NaN and infinities: " + valueOf + "; at path " + aVar2.n0());
                    }
                } catch (NumberFormatException e10) {
                    StringBuilder o10 = a0.f.o("Cannot parse ", M0, "; at path ");
                    o10.append(aVar2.n0());
                    throw new JsonParseException(o10.toString(), e10);
                }
            }
        };
        LONG_OR_DOUBLE = tVar2;
        t tVar3 = new t("BIG_DECIMAL", 3) { // from class: jh.t.d
            {
                a aVar2 = null;
            }

            @Override // jh.t, jh.u
            public BigDecimal readNumber(ph.a aVar2) {
                String M0 = aVar2.M0();
                try {
                    return new BigDecimal(M0);
                } catch (NumberFormatException e10) {
                    StringBuilder o10 = a0.f.o("Cannot parse ", M0, "; at path ");
                    o10.append(aVar2.n0());
                    throw new JsonParseException(o10.toString(), e10);
                }
            }
        };
        BIG_DECIMAL = tVar3;
        $VALUES = new t[]{aVar, tVar, tVar2, tVar3};
    }

    private t(String str, int i10) {
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) $VALUES.clone();
    }

    @Override // jh.u
    public abstract /* synthetic */ Number readNumber(ph.a aVar);

    public /* synthetic */ t(String str, int i10, a aVar) {
        this(str, i10);
    }
}
