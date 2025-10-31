package kb;

import a2.p;
import ag.x;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kb.a;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class c extends b {

    @NonNull
    public static final Parcelable.Creator<c> CREATOR = new k();

    /* renamed from: a, reason: collision with root package name */
    public final int f20802a;

    /* renamed from: b, reason: collision with root package name */
    public final Parcel f20803b;

    /* renamed from: c, reason: collision with root package name */
    public final int f20804c;

    /* renamed from: d, reason: collision with root package name */
    public final h f20805d;

    /* renamed from: e, reason: collision with root package name */
    public final String f20806e;

    /* renamed from: f, reason: collision with root package name */
    public int f20807f;

    /* renamed from: i, reason: collision with root package name */
    public int f20808i;

    public c(int i10, Parcel parcel, h hVar) {
        String str;
        this.f20802a = i10;
        r.j(parcel);
        this.f20803b = parcel;
        this.f20804c = 2;
        this.f20805d = hVar;
        if (hVar == null) {
            str = null;
        } else {
            str = hVar.f20817c;
        }
        this.f20806e = str;
        this.f20807f = 2;
    }

    public static void c(StringBuilder sb2, Map map, Parcel parcel) {
        boolean z10;
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((a.C0272a) entry.getValue()).f20797i, entry);
        }
        sb2.append('{');
        int x10 = SafeParcelReader.x(parcel);
        boolean z11 = false;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            Map.Entry entry2 = (Map.Entry) sparseArray.get((char) readInt);
            if (entry2 != null) {
                if (z11) {
                    sb2.append(",");
                }
                String str = (String) entry2.getKey();
                a.C0272a c0272a = (a.C0272a) entry2.getValue();
                p.q(sb2, "\"", str, "\":");
                if (c0272a.f20801s != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                BigInteger bigInteger = null;
                BigInteger bigInteger2 = null;
                Parcel[] parcelArr = null;
                boolean[] zArr = null;
                BigDecimal[] bigDecimalArr = null;
                double[] dArr = null;
                float[] fArr = null;
                long[] jArr = null;
                BigInteger[] bigIntegerArr = null;
                Parcel parcel2 = null;
                String str2 = null;
                String str3 = null;
                int i10 = c0272a.f20794d;
                if (z10) {
                    switch (i10) {
                        case 0:
                            e(sb2, c0272a, a.zaD(c0272a, Integer.valueOf(SafeParcelReader.r(readInt, parcel))));
                            break;
                        case 1:
                            int v4 = SafeParcelReader.v(readInt, parcel);
                            int dataPosition = parcel.dataPosition();
                            if (v4 != 0) {
                                byte[] createByteArray = parcel.createByteArray();
                                parcel.setDataPosition(dataPosition + v4);
                                bigInteger2 = new BigInteger(createByteArray);
                            }
                            e(sb2, c0272a, a.zaD(c0272a, bigInteger2));
                            break;
                        case 2:
                            e(sb2, c0272a, a.zaD(c0272a, Long.valueOf(SafeParcelReader.t(readInt, parcel))));
                            break;
                        case 3:
                            SafeParcelReader.z(parcel, readInt, 4);
                            e(sb2, c0272a, a.zaD(c0272a, Float.valueOf(parcel.readFloat())));
                            break;
                        case 4:
                            e(sb2, c0272a, a.zaD(c0272a, Double.valueOf(SafeParcelReader.n(readInt, parcel))));
                            break;
                        case 5:
                            e(sb2, c0272a, a.zaD(c0272a, SafeParcelReader.a(readInt, parcel)));
                            break;
                        case 6:
                            e(sb2, c0272a, a.zaD(c0272a, Boolean.valueOf(SafeParcelReader.l(readInt, parcel))));
                            break;
                        case 7:
                            e(sb2, c0272a, a.zaD(c0272a, SafeParcelReader.f(readInt, parcel)));
                            break;
                        case 8:
                        case 9:
                            e(sb2, c0272a, a.zaD(c0272a, SafeParcelReader.c(readInt, parcel)));
                            break;
                        case 10:
                            Bundle b9 = SafeParcelReader.b(readInt, parcel);
                            HashMap hashMap = new HashMap();
                            for (String str4 : b9.keySet()) {
                                String string = b9.getString(str4);
                                r.j(string);
                                hashMap.put(str4, string);
                            }
                            e(sb2, c0272a, a.zaD(c0272a, hashMap));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            throw new IllegalArgumentException(x.f("Unknown field out type = ", i10));
                    }
                } else {
                    boolean z12 = c0272a.f20795e;
                    String str5 = c0272a.f20799q;
                    if (z12) {
                        sb2.append("[");
                        switch (i10) {
                            case 0:
                                int[] d5 = SafeParcelReader.d(readInt, parcel);
                                int length = d5.length;
                                for (int i11 = 0; i11 < length; i11++) {
                                    if (i11 != 0) {
                                        sb2.append(",");
                                    }
                                    sb2.append(d5[i11]);
                                }
                                break;
                            case 1:
                                int v10 = SafeParcelReader.v(readInt, parcel);
                                int dataPosition2 = parcel.dataPosition();
                                if (v10 != 0) {
                                    int readInt2 = parcel.readInt();
                                    bigIntegerArr = new BigInteger[readInt2];
                                    for (int i12 = 0; i12 < readInt2; i12++) {
                                        bigIntegerArr[i12] = new BigInteger(parcel.createByteArray());
                                    }
                                    parcel.setDataPosition(dataPosition2 + v10);
                                }
                                int length2 = bigIntegerArr.length;
                                for (int i13 = 0; i13 < length2; i13++) {
                                    if (i13 != 0) {
                                        sb2.append(",");
                                    }
                                    sb2.append(bigIntegerArr[i13]);
                                }
                                break;
                            case 2:
                                int v11 = SafeParcelReader.v(readInt, parcel);
                                int dataPosition3 = parcel.dataPosition();
                                if (v11 != 0) {
                                    jArr = parcel.createLongArray();
                                    parcel.setDataPosition(dataPosition3 + v11);
                                }
                                int length3 = jArr.length;
                                for (int i14 = 0; i14 < length3; i14++) {
                                    if (i14 != 0) {
                                        sb2.append(",");
                                    }
                                    sb2.append(jArr[i14]);
                                }
                                break;
                            case 3:
                                int v12 = SafeParcelReader.v(readInt, parcel);
                                int dataPosition4 = parcel.dataPosition();
                                if (v12 != 0) {
                                    fArr = parcel.createFloatArray();
                                    parcel.setDataPosition(dataPosition4 + v12);
                                }
                                int length4 = fArr.length;
                                for (int i15 = 0; i15 < length4; i15++) {
                                    if (i15 != 0) {
                                        sb2.append(",");
                                    }
                                    sb2.append(fArr[i15]);
                                }
                                break;
                            case 4:
                                int v13 = SafeParcelReader.v(readInt, parcel);
                                int dataPosition5 = parcel.dataPosition();
                                if (v13 != 0) {
                                    dArr = parcel.createDoubleArray();
                                    parcel.setDataPosition(dataPosition5 + v13);
                                }
                                int length5 = dArr.length;
                                for (int i16 = 0; i16 < length5; i16++) {
                                    if (i16 != 0) {
                                        sb2.append(",");
                                    }
                                    sb2.append(dArr[i16]);
                                }
                                break;
                            case 5:
                                int v14 = SafeParcelReader.v(readInt, parcel);
                                int dataPosition6 = parcel.dataPosition();
                                if (v14 != 0) {
                                    int readInt3 = parcel.readInt();
                                    bigDecimalArr = new BigDecimal[readInt3];
                                    for (int i17 = 0; i17 < readInt3; i17++) {
                                        byte[] createByteArray2 = parcel.createByteArray();
                                        bigDecimalArr[i17] = new BigDecimal(new BigInteger(createByteArray2), parcel.readInt());
                                    }
                                    parcel.setDataPosition(dataPosition6 + v14);
                                }
                                int length6 = bigDecimalArr.length;
                                for (int i18 = 0; i18 < length6; i18++) {
                                    if (i18 != 0) {
                                        sb2.append(",");
                                    }
                                    sb2.append(bigDecimalArr[i18]);
                                }
                                break;
                            case 6:
                                int v15 = SafeParcelReader.v(readInt, parcel);
                                int dataPosition7 = parcel.dataPosition();
                                if (v15 != 0) {
                                    zArr = parcel.createBooleanArray();
                                    parcel.setDataPosition(dataPosition7 + v15);
                                }
                                int length7 = zArr.length;
                                for (int i19 = 0; i19 < length7; i19++) {
                                    if (i19 != 0) {
                                        sb2.append(",");
                                    }
                                    sb2.append(zArr[i19]);
                                }
                                break;
                            case 7:
                                String[] g4 = SafeParcelReader.g(readInt, parcel);
                                int length8 = g4.length;
                                for (int i20 = 0; i20 < length8; i20++) {
                                    if (i20 != 0) {
                                        sb2.append(",");
                                    }
                                    sb2.append("\"");
                                    sb2.append(g4[i20]);
                                    sb2.append("\"");
                                }
                                break;
                            case 8:
                            case 9:
                            case 10:
                                throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                            case 11:
                                int v16 = SafeParcelReader.v(readInt, parcel);
                                int dataPosition8 = parcel.dataPosition();
                                if (v16 != 0) {
                                    int readInt4 = parcel.readInt();
                                    Parcel[] parcelArr2 = new Parcel[readInt4];
                                    for (int i21 = 0; i21 < readInt4; i21++) {
                                        int readInt5 = parcel.readInt();
                                        if (readInt5 != 0) {
                                            int dataPosition9 = parcel.dataPosition();
                                            Parcel obtain = Parcel.obtain();
                                            obtain.appendFrom(parcel, dataPosition9, readInt5);
                                            parcelArr2[i21] = obtain;
                                            parcel.setDataPosition(dataPosition9 + readInt5);
                                        } else {
                                            parcelArr2[i21] = null;
                                        }
                                    }
                                    parcel.setDataPosition(dataPosition8 + v16);
                                    parcelArr = parcelArr2;
                                }
                                int length9 = parcelArr.length;
                                for (int i22 = 0; i22 < length9; i22++) {
                                    if (i22 > 0) {
                                        sb2.append(",");
                                    }
                                    parcelArr[i22].setDataPosition(0);
                                    r.j(str5);
                                    r.j(c0272a.f20800r);
                                    Map map2 = (Map) c0272a.f20800r.f20816b.get(str5);
                                    r.j(map2);
                                    c(sb2, map2, parcelArr[i22]);
                                }
                                break;
                            default:
                                throw new IllegalStateException("Unknown field type out.");
                        }
                        sb2.append("]");
                    } else {
                        switch (i10) {
                            case 0:
                                sb2.append(SafeParcelReader.r(readInt, parcel));
                                break;
                            case 1:
                                int v17 = SafeParcelReader.v(readInt, parcel);
                                int dataPosition10 = parcel.dataPosition();
                                if (v17 != 0) {
                                    byte[] createByteArray3 = parcel.createByteArray();
                                    parcel.setDataPosition(dataPosition10 + v17);
                                    bigInteger = new BigInteger(createByteArray3);
                                }
                                sb2.append(bigInteger);
                                break;
                            case 2:
                                sb2.append(SafeParcelReader.t(readInt, parcel));
                                break;
                            case 3:
                                SafeParcelReader.z(parcel, readInt, 4);
                                sb2.append(parcel.readFloat());
                                break;
                            case 4:
                                sb2.append(SafeParcelReader.n(readInt, parcel));
                                break;
                            case 5:
                                sb2.append(SafeParcelReader.a(readInt, parcel));
                                break;
                            case 6:
                                sb2.append(SafeParcelReader.l(readInt, parcel));
                                break;
                            case 7:
                                String f10 = SafeParcelReader.f(readInt, parcel);
                                sb2.append("\"");
                                sb2.append(mb.g.a(f10));
                                sb2.append("\"");
                                break;
                            case 8:
                                byte[] c10 = SafeParcelReader.c(readInt, parcel);
                                sb2.append("\"");
                                if (c10 != null) {
                                    str3 = Base64.encodeToString(c10, 0);
                                }
                                sb2.append(str3);
                                sb2.append("\"");
                                break;
                            case 9:
                                byte[] c11 = SafeParcelReader.c(readInt, parcel);
                                sb2.append("\"");
                                if (c11 != null) {
                                    str2 = Base64.encodeToString(c11, 10);
                                }
                                sb2.append(str2);
                                sb2.append("\"");
                                break;
                            case 10:
                                Bundle b10 = SafeParcelReader.b(readInt, parcel);
                                Set<String> keySet = b10.keySet();
                                sb2.append("{");
                                boolean z13 = true;
                                for (String str6 : keySet) {
                                    if (!z13) {
                                        sb2.append(",");
                                    }
                                    p.q(sb2, "\"", str6, "\":\"");
                                    sb2.append(mb.g.a(b10.getString(str6)));
                                    sb2.append("\"");
                                    z13 = false;
                                }
                                sb2.append("}");
                                break;
                            case 11:
                                int v18 = SafeParcelReader.v(readInt, parcel);
                                int dataPosition11 = parcel.dataPosition();
                                if (v18 != 0) {
                                    parcel2 = Parcel.obtain();
                                    parcel2.appendFrom(parcel, dataPosition11, v18);
                                    parcel.setDataPosition(dataPosition11 + v18);
                                }
                                parcel2.setDataPosition(0);
                                r.j(str5);
                                r.j(c0272a.f20800r);
                                Map map3 = (Map) c0272a.f20800r.f20816b.get(str5);
                                r.j(map3);
                                c(sb2, map3, parcel2);
                                break;
                            default:
                                throw new IllegalStateException("Unknown field type out");
                        }
                    }
                }
                z11 = true;
            }
        }
        if (parcel.dataPosition() == x10) {
            sb2.append('}');
            return;
        }
        throw new SafeParcelReader.ParseException(x.f("Overread allowed size end=", x10), parcel);
    }

    public static final void d(StringBuilder sb2, int i10, Object obj) {
        String str = null;
        switch (i10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb2.append(obj);
                return;
            case 7:
                sb2.append("\"");
                r.j(obj);
                sb2.append(mb.g.a(obj.toString()));
                sb2.append("\"");
                return;
            case 8:
                sb2.append("\"");
                byte[] bArr = (byte[]) obj;
                if (bArr != null) {
                    str = Base64.encodeToString(bArr, 0);
                }
                sb2.append(str);
                sb2.append("\"");
                return;
            case 9:
                sb2.append("\"");
                byte[] bArr2 = (byte[]) obj;
                if (bArr2 != null) {
                    str = Base64.encodeToString(bArr2, 10);
                }
                sb2.append(str);
                sb2.append("\"");
                return;
            case 10:
                r.j(obj);
                mb.h.a(sb2, (HashMap) obj);
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                throw new IllegalArgumentException(x.f("Unknown type = ", i10));
        }
    }

    public static final void e(StringBuilder sb2, a.C0272a c0272a, Object obj) {
        boolean z10 = c0272a.f20793c;
        int i10 = c0272a.f20792b;
        if (z10) {
            ArrayList arrayList = (ArrayList) obj;
            sb2.append("[");
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (i11 != 0) {
                    sb2.append(",");
                }
                d(sb2, i10, arrayList.get(i11));
            }
            sb2.append("]");
            return;
        }
        d(sb2, i10, obj);
    }

    @NonNull
    public final Parcel a() {
        int i10 = this.f20807f;
        Parcel parcel = this.f20803b;
        if (i10 != 0) {
            if (i10 == 1) {
                gb.b.s(this.f20808i, parcel);
                this.f20807f = 2;
            }
        } else {
            int r10 = gb.b.r(20293, parcel);
            this.f20808i = r10;
            gb.b.s(r10, parcel);
            this.f20807f = 2;
        }
        return parcel;
    }

    @Override // kb.a
    public final <T extends a> void addConcreteTypeArrayInternal(@NonNull a.C0272a c0272a, @NonNull String str, ArrayList<T> arrayList) {
        b(c0272a);
        ArrayList arrayList2 = new ArrayList();
        r.j(arrayList);
        arrayList.size();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList2.add(((c) arrayList.get(i10)).a());
        }
        int i11 = c0272a.f20797i;
        Parcel parcel = this.f20803b;
        int r10 = gb.b.r(i11, parcel);
        int size2 = arrayList2.size();
        parcel.writeInt(size2);
        for (int i12 = 0; i12 < size2; i12++) {
            Parcel parcel2 = (Parcel) arrayList2.get(i12);
            if (parcel2 != null) {
                parcel.writeInt(parcel2.dataSize());
                parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        gb.b.s(r10, parcel);
    }

    @Override // kb.a
    public final <T extends a> void addConcreteTypeInternal(@NonNull a.C0272a c0272a, @NonNull String str, @NonNull T t7) {
        b(c0272a);
        Parcel a10 = ((c) t7).a();
        Parcel parcel = this.f20803b;
        int i10 = c0272a.f20797i;
        if (a10 == null) {
            parcel.writeInt(i10 | 0);
            return;
        }
        int r10 = gb.b.r(i10, parcel);
        parcel.appendFrom(a10, 0, a10.dataSize());
        gb.b.s(r10, parcel);
    }

    public final void b(a.C0272a c0272a) {
        if (c0272a.f20797i != -1) {
            Parcel parcel = this.f20803b;
            if (parcel != null) {
                int i10 = this.f20807f;
                if (i10 != 0) {
                    if (i10 == 1) {
                        return;
                    } else {
                        throw new IllegalStateException("Attempted to parse JSON with a SafeParcelResponse object that is already filled with data.");
                    }
                } else {
                    this.f20808i = gb.b.r(20293, parcel);
                    this.f20807f = 1;
                    return;
                }
            }
            throw new IllegalStateException("Internal Parcel object is null.");
        }
        throw new IllegalStateException("Field does not have a valid safe parcelable field id.");
    }

    @Override // kb.a
    public final Map<String, a.C0272a<?, ?>> getFieldMappings() {
        h hVar = this.f20805d;
        if (hVar == null) {
            return null;
        }
        String str = this.f20806e;
        r.j(str);
        return (Map) hVar.f20816b.get(str);
    }

    @Override // kb.b, kb.a
    @NonNull
    public final Object getValueObject(@NonNull String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // kb.b, kb.a
    public final boolean isPrimitiveFieldSet(@NonNull String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // kb.a
    public final void setBooleanInternal(@NonNull a.C0272a<?, ?> c0272a, @NonNull String str, boolean z10) {
        b(c0272a);
        gb.b.a(this.f20803b, c0272a.f20797i, z10);
    }

    @Override // kb.a
    public final void setDecodedBytesInternal(@NonNull a.C0272a<?, ?> c0272a, @NonNull String str, byte[] bArr) {
        b(c0272a);
        gb.b.d(this.f20803b, c0272a.f20797i, bArr, true);
    }

    @Override // kb.a
    public final void setIntegerInternal(@NonNull a.C0272a<?, ?> c0272a, @NonNull String str, int i10) {
        b(c0272a);
        gb.b.g(this.f20803b, c0272a.f20797i, i10);
    }

    @Override // kb.a
    public final void setLongInternal(@NonNull a.C0272a<?, ?> c0272a, @NonNull String str, long j10) {
        b(c0272a);
        gb.b.j(this.f20803b, c0272a.f20797i, j10);
    }

    @Override // kb.a
    public final void setStringInternal(@NonNull a.C0272a<?, ?> c0272a, @NonNull String str, String str2) {
        b(c0272a);
        gb.b.m(this.f20803b, c0272a.f20797i, str2, true);
    }

    @Override // kb.a
    public final void setStringMapInternal(@NonNull a.C0272a<?, ?> c0272a, @NonNull String str, Map<String, String> map) {
        b(c0272a);
        Bundle bundle = new Bundle();
        r.j(map);
        for (String str2 : map.keySet()) {
            bundle.putString(str2, map.get(str2));
        }
        gb.b.c(this.f20803b, c0272a.f20797i, bundle, true);
    }

    @Override // kb.a
    public final void setStringsInternal(@NonNull a.C0272a<?, ?> c0272a, @NonNull String str, ArrayList<String> arrayList) {
        b(c0272a);
        r.j(arrayList);
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 < size; i10++) {
            strArr[i10] = arrayList.get(i10);
        }
        gb.b.n(this.f20803b, c0272a.f20797i, strArr, true);
    }

    @Override // kb.a
    @NonNull
    public final String toString() {
        h hVar = this.f20805d;
        r.k(hVar, "Cannot convert to JSON on client side.");
        Parcel a10 = a();
        a10.setDataPosition(0);
        StringBuilder sb2 = new StringBuilder(100);
        String str = this.f20806e;
        r.j(str);
        Map map = (Map) hVar.f20816b.get(str);
        r.j(map);
        c(sb2, map, a10);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        h hVar;
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f20802a);
        Parcel a10 = a();
        if (a10 != null) {
            int r11 = gb.b.r(2, parcel);
            parcel.appendFrom(a10, 0, a10.dataSize());
            gb.b.s(r11, parcel);
        }
        if (this.f20804c != 0) {
            hVar = this.f20805d;
        } else {
            hVar = null;
        }
        gb.b.l(parcel, 3, hVar, i10, false);
        gb.b.s(r10, parcel);
    }

    @Override // kb.a
    public final void zab(@NonNull a.C0272a c0272a, @NonNull String str, BigDecimal bigDecimal) {
        b(c0272a);
        Parcel parcel = this.f20803b;
        int i10 = c0272a.f20797i;
        if (bigDecimal == null) {
            parcel.writeInt(i10 | 0);
            return;
        }
        int r10 = gb.b.r(i10, parcel);
        parcel.writeByteArray(bigDecimal.unscaledValue().toByteArray());
        parcel.writeInt(bigDecimal.scale());
        gb.b.s(r10, parcel);
    }

    @Override // kb.a
    public final void zad(@NonNull a.C0272a c0272a, @NonNull String str, ArrayList arrayList) {
        b(c0272a);
        r.j(arrayList);
        int size = arrayList.size();
        BigDecimal[] bigDecimalArr = new BigDecimal[size];
        for (int i10 = 0; i10 < size; i10++) {
            bigDecimalArr[i10] = (BigDecimal) arrayList.get(i10);
        }
        int i11 = c0272a.f20797i;
        Parcel parcel = this.f20803b;
        int r10 = gb.b.r(i11, parcel);
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            parcel.writeByteArray(bigDecimalArr[i12].unscaledValue().toByteArray());
            parcel.writeInt(bigDecimalArr[i12].scale());
        }
        gb.b.s(r10, parcel);
    }

    @Override // kb.a
    public final void zaf(@NonNull a.C0272a c0272a, @NonNull String str, BigInteger bigInteger) {
        b(c0272a);
        Parcel parcel = this.f20803b;
        int i10 = c0272a.f20797i;
        if (bigInteger == null) {
            parcel.writeInt(i10 | 0);
            return;
        }
        int r10 = gb.b.r(i10, parcel);
        parcel.writeByteArray(bigInteger.toByteArray());
        gb.b.s(r10, parcel);
    }

    @Override // kb.a
    public final void zah(@NonNull a.C0272a c0272a, @NonNull String str, ArrayList arrayList) {
        b(c0272a);
        r.j(arrayList);
        int size = arrayList.size();
        BigInteger[] bigIntegerArr = new BigInteger[size];
        for (int i10 = 0; i10 < size; i10++) {
            bigIntegerArr[i10] = (BigInteger) arrayList.get(i10);
        }
        int i11 = c0272a.f20797i;
        Parcel parcel = this.f20803b;
        int r10 = gb.b.r(i11, parcel);
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            parcel.writeByteArray(bigIntegerArr[i12].toByteArray());
        }
        gb.b.s(r10, parcel);
    }

    @Override // kb.a
    public final void zak(@NonNull a.C0272a c0272a, @NonNull String str, ArrayList arrayList) {
        b(c0272a);
        r.j(arrayList);
        int size = arrayList.size();
        boolean[] zArr = new boolean[size];
        for (int i10 = 0; i10 < size; i10++) {
            zArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue();
        }
        int i11 = c0272a.f20797i;
        Parcel parcel = this.f20803b;
        int r10 = gb.b.r(i11, parcel);
        parcel.writeBooleanArray(zArr);
        gb.b.s(r10, parcel);
    }

    @Override // kb.a
    public final void zan(@NonNull a.C0272a c0272a, @NonNull String str, double d5) {
        b(c0272a);
        int i10 = c0272a.f20797i | 524288;
        Parcel parcel = this.f20803b;
        parcel.writeInt(i10);
        parcel.writeDouble(d5);
    }

    @Override // kb.a
    public final void zap(@NonNull a.C0272a c0272a, @NonNull String str, ArrayList arrayList) {
        b(c0272a);
        r.j(arrayList);
        int size = arrayList.size();
        double[] dArr = new double[size];
        for (int i10 = 0; i10 < size; i10++) {
            dArr[i10] = ((Double) arrayList.get(i10)).doubleValue();
        }
        int i11 = c0272a.f20797i;
        Parcel parcel = this.f20803b;
        int r10 = gb.b.r(i11, parcel);
        parcel.writeDoubleArray(dArr);
        gb.b.s(r10, parcel);
    }

    @Override // kb.a
    public final void zar(@NonNull a.C0272a c0272a, @NonNull String str, float f10) {
        b(c0272a);
        int i10 = c0272a.f20797i | 262144;
        Parcel parcel = this.f20803b;
        parcel.writeInt(i10);
        parcel.writeFloat(f10);
    }

    @Override // kb.a
    public final void zat(@NonNull a.C0272a c0272a, @NonNull String str, ArrayList arrayList) {
        b(c0272a);
        r.j(arrayList);
        int size = arrayList.size();
        float[] fArr = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            fArr[i10] = ((Float) arrayList.get(i10)).floatValue();
        }
        int i11 = c0272a.f20797i;
        Parcel parcel = this.f20803b;
        int r10 = gb.b.r(i11, parcel);
        parcel.writeFloatArray(fArr);
        gb.b.s(r10, parcel);
    }

    @Override // kb.a
    public final void zaw(@NonNull a.C0272a c0272a, @NonNull String str, ArrayList arrayList) {
        b(c0272a);
        r.j(arrayList);
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = ((Integer) arrayList.get(i10)).intValue();
        }
        gb.b.h(this.f20803b, c0272a.f20797i, iArr, true);
    }

    @Override // kb.a
    public final void zaz(@NonNull a.C0272a c0272a, @NonNull String str, ArrayList arrayList) {
        b(c0272a);
        r.j(arrayList);
        int size = arrayList.size();
        long[] jArr = new long[size];
        for (int i10 = 0; i10 < size; i10++) {
            jArr[i10] = ((Long) arrayList.get(i10)).longValue();
        }
        int i11 = c0272a.f20797i;
        Parcel parcel = this.f20803b;
        int r10 = gb.b.r(i11, parcel);
        parcel.writeLongArray(jArr);
        gb.b.s(r10, parcel);
    }
}
