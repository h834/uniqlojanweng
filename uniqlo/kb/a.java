package kb;

import a2.p;
import ag.x;
import android.os.Parcel;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.r;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public abstract class a {

    /* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    /* loaded from: classes.dex */
    public interface b<I, O> {
    }

    @NonNull
    public static final Object zaD(@NonNull C0272a c0272a, Object obj) {
        b bVar = c0272a.f20801s;
        if (bVar != null) {
            jb.a aVar = (jb.a) bVar;
            String str = (String) aVar.f17891c.get(((Integer) obj).intValue());
            if (str == null && aVar.f17890b.containsKey("gms_unknown")) {
                return "gms_unknown";
            }
            return str;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zaE(C0272a c0272a, Object obj) {
        int i10 = c0272a.f20794d;
        b bVar = c0272a.f20801s;
        r.j(bVar);
        HashMap hashMap = ((jb.a) bVar).f17890b;
        Integer num = (Integer) hashMap.get((String) obj);
        Integer num2 = num;
        if (num == null) {
            num2 = (Integer) hashMap.get("gms_unknown");
        }
        r.j(num2);
        String str = c0272a.f20796f;
        switch (i10) {
            case 0:
                setIntegerInternal(c0272a, str, num2.intValue());
                return;
            case 1:
                zaf(c0272a, str, (BigInteger) num2);
                return;
            case 2:
                setLongInternal(c0272a, str, ((Long) num2).longValue());
                return;
            case 3:
            default:
                throw new IllegalStateException(x.f("Unsupported type for conversion: ", i10));
            case 4:
                zan(c0272a, str, ((Double) num2).doubleValue());
                return;
            case 5:
                zab(c0272a, str, (BigDecimal) num2);
                return;
            case 6:
                setBooleanInternal(c0272a, str, ((Boolean) num2).booleanValue());
                return;
            case 7:
                setStringInternal(c0272a, str, (String) num2);
                return;
            case 8:
            case 9:
                setDecodedBytesInternal(c0272a, str, (byte[]) num2);
                return;
        }
    }

    private static final void zaF(StringBuilder sb2, C0272a c0272a, Object obj) {
        int i10 = c0272a.f20792b;
        if (i10 != 11) {
            if (i10 == 7) {
                sb2.append("\"");
                sb2.append(mb.g.a((String) obj));
                sb2.append("\"");
                return;
            }
            sb2.append(obj);
            return;
        }
        Class cls = c0272a.f20798p;
        r.j(cls);
        sb2.append(((a) cls.cast(obj)).toString());
    }

    private static final void zaG(String str) {
        if (Log.isLoggable("FastJsonResponse", 6)) {
            Log.e("FastJsonResponse", "Output field (" + str + ") has a null value, but expected a primitive");
        }
    }

    public <T extends a> void addConcreteTypeArrayInternal(@NonNull C0272a c0272a, @NonNull String str, ArrayList<T> arrayList) {
        throw new UnsupportedOperationException("Concrete type array not supported");
    }

    public <T extends a> void addConcreteTypeInternal(@NonNull C0272a c0272a, @NonNull String str, @NonNull T t7) {
        throw new UnsupportedOperationException("Concrete type not supported");
    }

    @NonNull
    public abstract Map<String, C0272a<?, ?>> getFieldMappings();

    public Object getFieldValue(@NonNull C0272a c0272a) {
        boolean z10;
        String str = c0272a.f20796f;
        if (c0272a.f20798p != null) {
            if (getValueObject(str) == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            Object[] objArr = {c0272a.f20796f};
            if (z10) {
                try {
                    return getClass().getMethod("get" + Character.toUpperCase(str.charAt(0)) + str.substring(1), new Class[0]).invoke(this, new Object[0]);
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
            }
            throw new IllegalStateException(String.format("Concrete field shouldn't be value object: %s", objArr));
        }
        return getValueObject(str);
    }

    public abstract Object getValueObject(@NonNull String str);

    public boolean isFieldSet(@NonNull C0272a c0272a) {
        if (c0272a.f20794d == 11) {
            if (c0272a.f20795e) {
                throw new UnsupportedOperationException("Concrete type arrays not supported");
            }
            throw new UnsupportedOperationException("Concrete types not supported");
        }
        return isPrimitiveFieldSet(c0272a.f20796f);
    }

    public abstract boolean isPrimitiveFieldSet(@NonNull String str);

    public void setBooleanInternal(@NonNull C0272a<?, ?> c0272a, @NonNull String str, boolean z10) {
        throw new UnsupportedOperationException("Boolean not supported");
    }

    public void setDecodedBytesInternal(@NonNull C0272a<?, ?> c0272a, @NonNull String str, byte[] bArr) {
        throw new UnsupportedOperationException("byte[] not supported");
    }

    public void setIntegerInternal(@NonNull C0272a<?, ?> c0272a, @NonNull String str, int i10) {
        throw new UnsupportedOperationException("Integer not supported");
    }

    public void setLongInternal(@NonNull C0272a<?, ?> c0272a, @NonNull String str, long j10) {
        throw new UnsupportedOperationException("Long not supported");
    }

    public void setStringInternal(@NonNull C0272a<?, ?> c0272a, @NonNull String str, String str2) {
        throw new UnsupportedOperationException("String not supported");
    }

    public void setStringMapInternal(@NonNull C0272a<?, ?> c0272a, @NonNull String str, Map<String, String> map) {
        throw new UnsupportedOperationException("String map not supported");
    }

    public void setStringsInternal(@NonNull C0272a<?, ?> c0272a, @NonNull String str, ArrayList<String> arrayList) {
        throw new UnsupportedOperationException("String list not supported");
    }

    @NonNull
    public String toString() {
        Map<String, C0272a<?, ?>> fieldMappings = getFieldMappings();
        StringBuilder sb2 = new StringBuilder(100);
        for (String str : fieldMappings.keySet()) {
            C0272a<?, ?> c0272a = fieldMappings.get(str);
            if (isFieldSet(c0272a)) {
                Object zaD = zaD(c0272a, getFieldValue(c0272a));
                if (sb2.length() == 0) {
                    sb2.append("{");
                } else {
                    sb2.append(",");
                }
                p.q(sb2, "\"", str, "\":");
                if (zaD == null) {
                    sb2.append("null");
                } else {
                    switch (c0272a.f20794d) {
                        case 8:
                            sb2.append("\"");
                            sb2.append(Base64.encodeToString((byte[]) zaD, 0));
                            sb2.append("\"");
                            break;
                        case 9:
                            sb2.append("\"");
                            sb2.append(Base64.encodeToString((byte[]) zaD, 10));
                            sb2.append("\"");
                            break;
                        case 10:
                            mb.h.a(sb2, (HashMap) zaD);
                            break;
                        default:
                            if (c0272a.f20793c) {
                                ArrayList arrayList = (ArrayList) zaD;
                                sb2.append("[");
                                int size = arrayList.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    if (i10 > 0) {
                                        sb2.append(",");
                                    }
                                    Object obj = arrayList.get(i10);
                                    if (obj != null) {
                                        zaF(sb2, c0272a, obj);
                                    }
                                }
                                sb2.append("]");
                                break;
                            } else {
                                zaF(sb2, c0272a, zaD);
                                break;
                            }
                    }
                }
            }
        }
        if (sb2.length() > 0) {
            sb2.append("}");
        } else {
            sb2.append("{}");
        }
        return sb2.toString();
    }

    public final void zaA(@NonNull C0272a c0272a, String str) {
        if (c0272a.f20801s != null) {
            zaE(c0272a, str);
        } else {
            setStringInternal(c0272a, c0272a.f20796f, str);
        }
    }

    public final void zaB(@NonNull C0272a c0272a, Map map) {
        if (c0272a.f20801s != null) {
            zaE(c0272a, map);
        } else {
            setStringMapInternal(c0272a, c0272a.f20796f, map);
        }
    }

    public final void zaC(@NonNull C0272a c0272a, ArrayList arrayList) {
        if (c0272a.f20801s != null) {
            zaE(c0272a, arrayList);
        } else {
            setStringsInternal(c0272a, c0272a.f20796f, arrayList);
        }
    }

    public final void zaa(@NonNull C0272a c0272a, BigDecimal bigDecimal) {
        if (c0272a.f20801s != null) {
            zaE(c0272a, bigDecimal);
        } else {
            zab(c0272a, c0272a.f20796f, bigDecimal);
        }
    }

    public void zab(@NonNull C0272a c0272a, @NonNull String str, BigDecimal bigDecimal) {
        throw new UnsupportedOperationException("BigDecimal not supported");
    }

    public final void zac(@NonNull C0272a c0272a, ArrayList arrayList) {
        if (c0272a.f20801s != null) {
            zaE(c0272a, arrayList);
        } else {
            zad(c0272a, c0272a.f20796f, arrayList);
        }
    }

    public void zad(@NonNull C0272a c0272a, @NonNull String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("BigDecimal list not supported");
    }

    public final void zae(@NonNull C0272a c0272a, BigInteger bigInteger) {
        if (c0272a.f20801s != null) {
            zaE(c0272a, bigInteger);
        } else {
            zaf(c0272a, c0272a.f20796f, bigInteger);
        }
    }

    public void zaf(@NonNull C0272a c0272a, @NonNull String str, BigInteger bigInteger) {
        throw new UnsupportedOperationException("BigInteger not supported");
    }

    public final void zag(@NonNull C0272a c0272a, ArrayList arrayList) {
        if (c0272a.f20801s != null) {
            zaE(c0272a, arrayList);
        } else {
            zah(c0272a, c0272a.f20796f, arrayList);
        }
    }

    public void zah(@NonNull C0272a c0272a, @NonNull String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("BigInteger list not supported");
    }

    public final void zai(@NonNull C0272a c0272a, boolean z10) {
        if (c0272a.f20801s != null) {
            zaE(c0272a, Boolean.valueOf(z10));
        } else {
            setBooleanInternal(c0272a, c0272a.f20796f, z10);
        }
    }

    public final void zaj(@NonNull C0272a c0272a, ArrayList arrayList) {
        if (c0272a.f20801s != null) {
            zaE(c0272a, arrayList);
        } else {
            zak(c0272a, c0272a.f20796f, arrayList);
        }
    }

    public void zak(@NonNull C0272a c0272a, @NonNull String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Boolean list not supported");
    }

    public final void zal(@NonNull C0272a c0272a, byte[] bArr) {
        if (c0272a.f20801s != null) {
            zaE(c0272a, bArr);
        } else {
            setDecodedBytesInternal(c0272a, c0272a.f20796f, bArr);
        }
    }

    public final void zam(@NonNull C0272a c0272a, double d5) {
        if (c0272a.f20801s != null) {
            zaE(c0272a, Double.valueOf(d5));
        } else {
            zan(c0272a, c0272a.f20796f, d5);
        }
    }

    public void zan(@NonNull C0272a c0272a, @NonNull String str, double d5) {
        throw new UnsupportedOperationException("Double not supported");
    }

    public final void zao(@NonNull C0272a c0272a, ArrayList arrayList) {
        if (c0272a.f20801s != null) {
            zaE(c0272a, arrayList);
        } else {
            zap(c0272a, c0272a.f20796f, arrayList);
        }
    }

    public void zap(@NonNull C0272a c0272a, @NonNull String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Double list not supported");
    }

    public final void zaq(@NonNull C0272a c0272a, float f10) {
        if (c0272a.f20801s != null) {
            zaE(c0272a, Float.valueOf(f10));
        } else {
            zar(c0272a, c0272a.f20796f, f10);
        }
    }

    public void zar(@NonNull C0272a c0272a, @NonNull String str, float f10) {
        throw new UnsupportedOperationException("Float not supported");
    }

    public final void zas(@NonNull C0272a c0272a, ArrayList arrayList) {
        if (c0272a.f20801s != null) {
            zaE(c0272a, arrayList);
        } else {
            zat(c0272a, c0272a.f20796f, arrayList);
        }
    }

    public void zat(@NonNull C0272a c0272a, @NonNull String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Float list not supported");
    }

    public final void zau(@NonNull C0272a c0272a, int i10) {
        if (c0272a.f20801s != null) {
            zaE(c0272a, Integer.valueOf(i10));
        } else {
            setIntegerInternal(c0272a, c0272a.f20796f, i10);
        }
    }

    public final void zav(@NonNull C0272a c0272a, ArrayList arrayList) {
        if (c0272a.f20801s != null) {
            zaE(c0272a, arrayList);
        } else {
            zaw(c0272a, c0272a.f20796f, arrayList);
        }
    }

    public void zaw(@NonNull C0272a c0272a, @NonNull String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Integer list not supported");
    }

    public final void zax(@NonNull C0272a c0272a, long j10) {
        if (c0272a.f20801s != null) {
            zaE(c0272a, Long.valueOf(j10));
        } else {
            setLongInternal(c0272a, c0272a.f20796f, j10);
        }
    }

    public final void zay(@NonNull C0272a c0272a, ArrayList arrayList) {
        if (c0272a.f20801s != null) {
            zaE(c0272a, arrayList);
        } else {
            zaz(c0272a, c0272a.f20796f, arrayList);
        }
    }

    public void zaz(@NonNull C0272a c0272a, @NonNull String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Long list not supported");
    }

    /* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    /* renamed from: kb.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0272a<I, O> extends gb.a {
        public static final d CREATOR = new d();

        /* renamed from: a, reason: collision with root package name */
        public final int f20791a;

        /* renamed from: b, reason: collision with root package name */
        public final int f20792b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f20793c;

        /* renamed from: d, reason: collision with root package name */
        public final int f20794d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f20795e;

        /* renamed from: f, reason: collision with root package name */
        @NonNull
        public final String f20796f;

        /* renamed from: i, reason: collision with root package name */
        public final int f20797i;

        /* renamed from: p, reason: collision with root package name */
        public final Class f20798p;

        /* renamed from: q, reason: collision with root package name */
        public final String f20799q;

        /* renamed from: r, reason: collision with root package name */
        public h f20800r;

        /* renamed from: s, reason: collision with root package name */
        public final b f20801s;

        public C0272a(int i10, int i11, boolean z10, int i12, boolean z11, String str, int i13, String str2, jb.b bVar) {
            this.f20791a = i10;
            this.f20792b = i11;
            this.f20793c = z10;
            this.f20794d = i12;
            this.f20795e = z11;
            this.f20796f = str;
            this.f20797i = i13;
            if (str2 == null) {
                this.f20798p = null;
                this.f20799q = null;
            } else {
                this.f20798p = c.class;
                this.f20799q = str2;
            }
            if (bVar == null) {
                this.f20801s = null;
                return;
            }
            jb.a aVar = bVar.f17893b;
            if (aVar != null) {
                this.f20801s = aVar;
                return;
            }
            throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
        }

        @NonNull
        public static C0272a X(int i10, @NonNull String str) {
            return new C0272a(7, true, 7, true, str, i10, null);
        }

        @NonNull
        public final String toString() {
            p.a aVar = new p.a(this);
            aVar.a(Integer.valueOf(this.f20791a), "versionCode");
            aVar.a(Integer.valueOf(this.f20792b), "typeIn");
            aVar.a(Boolean.valueOf(this.f20793c), "typeInArray");
            aVar.a(Integer.valueOf(this.f20794d), "typeOut");
            aVar.a(Boolean.valueOf(this.f20795e), "typeOutArray");
            aVar.a(this.f20796f, "outputFieldName");
            aVar.a(Integer.valueOf(this.f20797i), "safeParcelFieldId");
            String str = this.f20799q;
            if (str == null) {
                str = null;
            }
            aVar.a(str, "concreteTypeName");
            Class cls = this.f20798p;
            if (cls != null) {
                aVar.a(cls.getCanonicalName(), "concreteType.class");
            }
            b bVar = this.f20801s;
            if (bVar != null) {
                aVar.a(bVar.getClass().getCanonicalName(), "converterName");
            }
            return aVar.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            int r10 = gb.b.r(20293, parcel);
            gb.b.g(parcel, 1, this.f20791a);
            gb.b.g(parcel, 2, this.f20792b);
            gb.b.a(parcel, 3, this.f20793c);
            gb.b.g(parcel, 4, this.f20794d);
            gb.b.a(parcel, 5, this.f20795e);
            gb.b.m(parcel, 6, this.f20796f, false);
            gb.b.g(parcel, 7, this.f20797i);
            jb.b bVar = null;
            String str = this.f20799q;
            if (str == null) {
                str = null;
            }
            gb.b.m(parcel, 8, str, false);
            b bVar2 = this.f20801s;
            if (bVar2 != null) {
                if (bVar2 instanceof jb.a) {
                    bVar = new jb.b((jb.a) bVar2);
                } else {
                    throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
                }
            }
            gb.b.l(parcel, 9, bVar, i10, false);
            gb.b.s(r10, parcel);
        }

        public C0272a(int i10, boolean z10, int i11, boolean z11, @NonNull String str, int i12, Class cls) {
            this.f20791a = 1;
            this.f20792b = i10;
            this.f20793c = z10;
            this.f20794d = i11;
            this.f20795e = z11;
            this.f20796f = str;
            this.f20797i = i12;
            this.f20798p = cls;
            if (cls == null) {
                this.f20799q = null;
            } else {
                this.f20799q = cls.getCanonicalName();
            }
            this.f20801s = null;
        }
    }
}
