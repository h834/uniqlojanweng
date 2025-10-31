package xa;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.zzbz;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kb.a;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class b extends zzbz {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f35217f;

    /* renamed from: a, reason: collision with root package name */
    public final Set f35218a;

    /* renamed from: b, reason: collision with root package name */
    public final int f35219b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f35220c;

    /* renamed from: d, reason: collision with root package name */
    public final int f35221d;

    /* renamed from: e, reason: collision with root package name */
    public e f35222e;

    static {
        HashMap hashMap = new HashMap();
        f35217f = hashMap;
        hashMap.put("authenticatorData", new a.C0272a(11, true, 11, true, "authenticatorData", 2, g.class));
        hashMap.put("progress", new a.C0272a(11, false, 11, false, "progress", 4, e.class));
    }

    public b() {
        this.f35218a = new HashSet(1);
        this.f35219b = 1;
    }

    @Override // kb.a
    public final void addConcreteTypeArrayInternal(a.C0272a c0272a, String str, ArrayList arrayList) {
        int i10 = c0272a.f20797i;
        if (i10 == 2) {
            this.f35220c = arrayList;
            this.f35218a.add(Integer.valueOf(i10));
            return;
        }
        throw new IllegalArgumentException(String.format("Field with id=%d is not a known ConcreteTypeArray type. Found %s", Integer.valueOf(i10), arrayList.getClass().getCanonicalName()));
    }

    @Override // kb.a
    public final void addConcreteTypeInternal(a.C0272a c0272a, String str, kb.a aVar) {
        int i10 = c0272a.f20797i;
        if (i10 == 4) {
            this.f35222e = (e) aVar;
            this.f35218a.add(Integer.valueOf(i10));
            return;
        }
        throw new IllegalArgumentException(String.format("Field with id=%d is not a known custom type. Found %s", Integer.valueOf(i10), aVar.getClass().getCanonicalName()));
    }

    @Override // kb.a
    public final /* synthetic */ Map getFieldMappings() {
        return f35217f;
    }

    @Override // kb.a
    public final Object getFieldValue(a.C0272a c0272a) {
        int i10 = c0272a.f20797i;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 4) {
                    return this.f35222e;
                }
                throw new IllegalStateException("Unknown SafeParcelable id=" + c0272a.f20797i);
            }
            return this.f35220c;
        }
        return Integer.valueOf(this.f35219b);
    }

    @Override // kb.a
    public final boolean isFieldSet(a.C0272a c0272a) {
        return this.f35218a.contains(Integer.valueOf(c0272a.f20797i));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        Set set = this.f35218a;
        if (set.contains(1)) {
            gb.b.g(parcel, 1, this.f35219b);
        }
        if (set.contains(2)) {
            gb.b.q(parcel, 2, this.f35220c, true);
        }
        if (set.contains(3)) {
            gb.b.g(parcel, 3, this.f35221d);
        }
        if (set.contains(4)) {
            gb.b.l(parcel, 4, this.f35222e, i10, true);
        }
        gb.b.s(r10, parcel);
    }

    public b(HashSet hashSet, int i10, ArrayList arrayList, int i11, e eVar) {
        this.f35218a = hashSet;
        this.f35219b = i10;
        this.f35220c = arrayList;
        this.f35221d = i11;
        this.f35222e = eVar;
    }
}
