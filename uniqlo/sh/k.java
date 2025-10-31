package sh;

import java.util.EnumMap;
import java.util.Map;

/* compiled from: Result.java */
/* loaded from: classes2.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final String f30819a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f30820b;

    /* renamed from: c, reason: collision with root package name */
    public m[] f30821c;

    /* renamed from: d, reason: collision with root package name */
    public final a f30822d;

    /* renamed from: e, reason: collision with root package name */
    public Map<l, Object> f30823e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(String str, byte[] bArr, m[] mVarArr, a aVar) {
        this(str, bArr, mVarArr, aVar, 0);
        System.currentTimeMillis();
    }

    public final void a(Map<l, Object> map) {
        if (map != null) {
            Map<l, Object> map2 = this.f30823e;
            if (map2 == null) {
                this.f30823e = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public final void b(l lVar, Object obj) {
        if (this.f30823e == null) {
            this.f30823e = new EnumMap(l.class);
        }
        this.f30823e.put(lVar, obj);
    }

    public final String toString() {
        return this.f30819a;
    }

    public k(String str, byte[] bArr, m[] mVarArr, a aVar, int i10) {
        this.f30819a = str;
        this.f30820b = bArr;
        this.f30821c = mVarArr;
        this.f30822d = aVar;
        this.f30823e = null;
    }
}
