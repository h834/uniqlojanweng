package xa;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.zzbz;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kb.a;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class g extends zzbz {
    public static final Parcelable.Creator<g> CREATOR = new h();

    /* renamed from: i, reason: collision with root package name */
    public static final HashMap f35230i;

    /* renamed from: a, reason: collision with root package name */
    public final Set f35231a;

    /* renamed from: b, reason: collision with root package name */
    public final int f35232b;

    /* renamed from: c, reason: collision with root package name */
    public i f35233c;

    /* renamed from: d, reason: collision with root package name */
    public String f35234d;

    /* renamed from: e, reason: collision with root package name */
    public String f35235e;

    /* renamed from: f, reason: collision with root package name */
    public final String f35236f;

    static {
        HashMap hashMap = new HashMap();
        f35230i = hashMap;
        hashMap.put("authenticatorInfo", new a.C0272a(11, false, 11, false, "authenticatorInfo", 2, i.class));
        hashMap.put("signature", new a.C0272a(7, false, 7, false, "signature", 3, null));
        hashMap.put("package", new a.C0272a(7, false, 7, false, "package", 4, null));
    }

    public g() {
        this.f35231a = new HashSet(3);
        this.f35232b = 1;
    }

    @Override // kb.a
    public final void addConcreteTypeInternal(a.C0272a c0272a, String str, kb.a aVar) {
        int i10 = c0272a.f20797i;
        if (i10 == 2) {
            this.f35233c = (i) aVar;
            this.f35231a.add(Integer.valueOf(i10));
            return;
        }
        throw new IllegalArgumentException(String.format("Field with id=%d is not a known custom type. Found %s", Integer.valueOf(i10), aVar.getClass().getCanonicalName()));
    }

    @Override // kb.a
    public final /* synthetic */ Map getFieldMappings() {
        return f35230i;
    }

    @Override // kb.a
    public final Object getFieldValue(a.C0272a c0272a) {
        int i10 = c0272a.f20797i;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return this.f35235e;
                    }
                    throw new IllegalStateException("Unknown SafeParcelable id=" + c0272a.f20797i);
                }
                return this.f35234d;
            }
            return this.f35233c;
        }
        return Integer.valueOf(this.f35232b);
    }

    @Override // kb.a
    public final boolean isFieldSet(a.C0272a c0272a) {
        return this.f35231a.contains(Integer.valueOf(c0272a.f20797i));
    }

    @Override // kb.a
    public final void setStringInternal(a.C0272a c0272a, String str, String str2) {
        int i10 = c0272a.f20797i;
        if (i10 != 3) {
            if (i10 == 4) {
                this.f35235e = str2;
            } else {
                throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a string.", Integer.valueOf(i10)));
            }
        } else {
            this.f35234d = str2;
        }
        this.f35231a.add(Integer.valueOf(i10));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        Set set = this.f35231a;
        if (set.contains(1)) {
            gb.b.g(parcel, 1, this.f35232b);
        }
        if (set.contains(2)) {
            gb.b.l(parcel, 2, this.f35233c, i10, true);
        }
        if (set.contains(3)) {
            gb.b.m(parcel, 3, this.f35234d, true);
        }
        if (set.contains(4)) {
            gb.b.m(parcel, 4, this.f35235e, true);
        }
        if (set.contains(5)) {
            gb.b.m(parcel, 5, this.f35236f, true);
        }
        gb.b.s(r10, parcel);
    }

    public g(HashSet hashSet, int i10, i iVar, String str, String str2, String str3) {
        this.f35231a = hashSet;
        this.f35232b = i10;
        this.f35233c = iVar;
        this.f35234d = str;
        this.f35235e = str2;
        this.f35236f = str3;
    }
}
