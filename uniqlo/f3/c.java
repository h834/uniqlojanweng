package f3;

import androidx.media3.extractor.flv.TagPayloadReader;
import b3.m;
import d2.q;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ScriptTagPayloadReader.java */
/* loaded from: classes.dex */
public final class c extends TagPayloadReader {

    /* renamed from: b, reason: collision with root package name */
    public long f13489b;

    /* renamed from: c, reason: collision with root package name */
    public long[] f13490c;

    /* renamed from: d, reason: collision with root package name */
    public long[] f13491d;

    public c() {
        super(new m());
        this.f13489b = -9223372036854775807L;
        this.f13490c = new long[0];
        this.f13491d = new long[0];
    }

    public static Serializable b(int i10, q qVar) {
        if (i10 != 0) {
            boolean z10 = true;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 8) {
                            if (i10 != 10) {
                                if (i10 != 11) {
                                    return null;
                                }
                                Date date = new Date((long) Double.valueOf(Double.longBitsToDouble(qVar.o())).doubleValue());
                                qVar.H(2);
                                return date;
                            }
                            int y10 = qVar.y();
                            ArrayList arrayList = new ArrayList(y10);
                            for (int i11 = 0; i11 < y10; i11++) {
                                Serializable b9 = b(qVar.v(), qVar);
                                if (b9 != null) {
                                    arrayList.add(b9);
                                }
                            }
                            return arrayList;
                        }
                        return c(qVar);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String d5 = d(qVar);
                        int v4 = qVar.v();
                        if (v4 == 9) {
                            return hashMap;
                        }
                        Serializable b10 = b(v4, qVar);
                        if (b10 != null) {
                            hashMap.put(d5, b10);
                        }
                    }
                } else {
                    return d(qVar);
                }
            } else {
                if (qVar.v() != 1) {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(qVar.o()));
        }
    }

    public static HashMap<String, Object> c(q qVar) {
        int y10 = qVar.y();
        HashMap<String, Object> hashMap = new HashMap<>(y10);
        for (int i10 = 0; i10 < y10; i10++) {
            String d5 = d(qVar);
            Serializable b9 = b(qVar.v(), qVar);
            if (b9 != null) {
                hashMap.put(d5, b9);
            }
        }
        return hashMap;
    }

    public static String d(q qVar) {
        int A = qVar.A();
        int i10 = qVar.f11344b;
        qVar.H(A);
        return new String(qVar.f11343a, i10, A);
    }

    public final boolean a(long j10, q qVar) {
        if (qVar.v() != 2 || !"onMetaData".equals(d(qVar)) || qVar.f11345c - qVar.f11344b == 0 || qVar.v() != 8) {
            return false;
        }
        HashMap<String, Object> c10 = c(qVar);
        Object obj = c10.get("duration");
        if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            if (doubleValue > 0.0d) {
                this.f13489b = (long) (doubleValue * 1000000.0d);
            }
        }
        Object obj2 = c10.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f13490c = new long[size];
                this.f13491d = new long[size];
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj5 = list.get(i10);
                    Object obj6 = list2.get(i10);
                    if ((obj6 instanceof Double) && (obj5 instanceof Double)) {
                        this.f13490c[i10] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                        this.f13491d[i10] = ((Double) obj5).longValue();
                    } else {
                        this.f13490c = new long[0];
                        this.f13491d = new long[0];
                        break;
                    }
                }
            }
        }
        return false;
    }
}
