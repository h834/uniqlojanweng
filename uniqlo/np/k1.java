package np;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.logging.Logger;

/* compiled from: JsonParser.java */
/* loaded from: classes2.dex */
public final class k1 {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f24969a = Logger.getLogger(k1.class.getName());

    /* compiled from: JsonParser.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24970a;

        static {
            int[] iArr = new int[ph.b.values().length];
            f24970a = iArr;
            try {
                iArr[ph.b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24970a[ph.b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24970a[ph.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24970a[ph.b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24970a[ph.b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24970a[ph.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static Object a(ph.a aVar) {
        aj.t.D("unexpected end of JSON", aVar.s0());
        boolean z10 = true;
        switch (a.f24970a[aVar.O0().ordinal()]) {
            case 1:
                aVar.a();
                ArrayList arrayList = new ArrayList();
                while (aVar.s0()) {
                    arrayList.add(a(aVar));
                }
                if (aVar.O0() != ph.b.END_ARRAY) {
                    z10 = false;
                }
                aj.t.D("Bad token: " + aVar.m0(false), z10);
                aVar.d0();
                return Collections.unmodifiableList(arrayList);
            case 2:
                aVar.h();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (aVar.s0()) {
                    linkedHashMap.put(aVar.I0(), a(aVar));
                }
                if (aVar.O0() != ph.b.END_OBJECT) {
                    z10 = false;
                }
                aj.t.D("Bad token: " + aVar.m0(false), z10);
                aVar.e0();
                return Collections.unmodifiableMap(linkedHashMap);
            case 3:
                return aVar.M0();
            case 4:
                return Double.valueOf(aVar.B0());
            case 5:
                return Boolean.valueOf(aVar.y0());
            case 6:
                aVar.K0();
                return null;
            default:
                StringBuilder sb2 = new StringBuilder("Bad token: ");
                sb2.append(aVar.m0(false));
                throw new IllegalStateException(sb2.toString());
        }
    }
}
