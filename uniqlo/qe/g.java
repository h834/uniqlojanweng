package qe;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.p002firebaseauthapi.zzagl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class g extends pe.f {
    public static final Parcelable.Creator<g> CREATOR = new i();

    /* renamed from: a, reason: collision with root package name */
    public zzagl f28362a;

    /* renamed from: b, reason: collision with root package name */
    public i1 f28363b;

    /* renamed from: c, reason: collision with root package name */
    public final String f28364c;

    /* renamed from: d, reason: collision with root package name */
    public final String f28365d;

    /* renamed from: e, reason: collision with root package name */
    public List<i1> f28366e;

    /* renamed from: f, reason: collision with root package name */
    public List<String> f28367f;

    /* renamed from: i, reason: collision with root package name */
    public String f28368i;

    /* renamed from: p, reason: collision with root package name */
    public Boolean f28369p;

    /* renamed from: q, reason: collision with root package name */
    public h f28370q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f28371r;

    /* renamed from: s, reason: collision with root package name */
    public pe.o0 f28372s;

    /* renamed from: t, reason: collision with root package name */
    public z f28373t;
    public List<pe.f0> u;

    public g(fe.f fVar, ArrayList arrayList) {
        com.google.android.gms.common.internal.r.j(fVar);
        fVar.a();
        this.f28364c = fVar.f13783b;
        this.f28365d = "com.google.firebase.auth.internal.DefaultFirebaseUser";
        this.f28368i = "2";
        c0(arrayList);
    }

    @Override // pe.y
    @NonNull
    public final String B() {
        return this.f28363b.f28384b;
    }

    @Override // pe.f
    public final /* synthetic */ j X() {
        return new j(this);
    }

    @Override // pe.f
    @NonNull
    public final List<? extends pe.y> Y() {
        return this.f28366e;
    }

    @Override // pe.f
    public final String Z() {
        Map map;
        zzagl zzaglVar = this.f28362a;
        if (zzaglVar == null || zzaglVar.zzc() == null || (map = (Map) w.a(this.f28362a.zzc()).f27408a.get("firebase")) == null) {
            return null;
        }
        return (String) map.get("tenant");
    }

    @Override // pe.f
    @NonNull
    public final String a0() {
        return this.f28363b.f28383a;
    }

    @Override // pe.f
    public final boolean b0() {
        String str;
        Boolean bool = this.f28369p;
        if (bool == null || bool.booleanValue()) {
            zzagl zzaglVar = this.f28362a;
            if (zzaglVar != null) {
                Map map = (Map) w.a(zzaglVar.zzc()).f27408a.get("firebase");
                if (map != null) {
                    str = (String) map.get("sign_in_provider");
                } else {
                    str = null;
                }
            } else {
                str = "";
            }
            boolean z10 = true;
            if (this.f28366e.size() > 1 || (str != null && str.equals("custom"))) {
                z10 = false;
            }
            this.f28369p = Boolean.valueOf(z10);
        }
        return this.f28369p.booleanValue();
    }

    @Override // pe.f
    @NonNull
    public final synchronized g c0(List list) {
        com.google.android.gms.common.internal.r.j(list);
        this.f28366e = new ArrayList(list.size());
        this.f28367f = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            pe.y yVar = (pe.y) list.get(i10);
            if (yVar.B().equals("firebase")) {
                this.f28363b = (i1) yVar;
            } else {
                this.f28367f.add(yVar.B());
            }
            this.f28366e.add((i1) yVar);
        }
        if (this.f28363b == null) {
            this.f28363b = this.f28366e.get(0);
        }
        return this;
    }

    @Override // pe.f
    public final void e0(zzagl zzaglVar) {
        com.google.android.gms.common.internal.r.j(zzaglVar);
        this.f28362a = zzaglVar;
    }

    @Override // pe.f
    public final /* synthetic */ g f0() {
        this.f28369p = Boolean.FALSE;
        return this;
    }

    @Override // pe.f
    public final void g0(List<pe.f0> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.u = list;
    }

    @Override // pe.f
    @NonNull
    public final zzagl h0() {
        return this.f28362a;
    }

    @Override // pe.f
    public final void i0(ArrayList arrayList) {
        z zVar;
        if (arrayList.isEmpty()) {
            zVar = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                pe.k kVar = (pe.k) it.next();
                if (kVar instanceof pe.t) {
                    arrayList2.add((pe.t) kVar);
                } else if (kVar instanceof pe.w) {
                    arrayList3.add((pe.w) kVar);
                }
            }
            zVar = new z(arrayList2, arrayList3);
        }
        this.f28373t = zVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.l(parcel, 1, this.f28362a, i10, false);
        gb.b.l(parcel, 2, this.f28363b, i10, false);
        gb.b.m(parcel, 3, this.f28364c, false);
        gb.b.m(parcel, 4, this.f28365d, false);
        gb.b.q(parcel, 5, this.f28366e, false);
        gb.b.o(parcel, 6, this.f28367f);
        gb.b.m(parcel, 7, this.f28368i, false);
        gb.b.b(parcel, 8, Boolean.valueOf(b0()));
        gb.b.l(parcel, 9, this.f28370q, i10, false);
        gb.b.a(parcel, 10, this.f28371r);
        gb.b.l(parcel, 11, this.f28372s, i10, false);
        gb.b.l(parcel, 12, this.f28373t, i10, false);
        gb.b.q(parcel, 13, this.u, false);
        gb.b.s(r10, parcel);
    }

    @Override // pe.f
    @NonNull
    public final String zzd() {
        return this.f28362a.zzc();
    }

    @Override // pe.f
    @NonNull
    public final String zze() {
        return this.f28362a.zzf();
    }

    @Override // pe.f
    public final List<pe.f0> zzf() {
        return this.u;
    }

    @Override // pe.f
    public final List<String> zzg() {
        return this.f28367f;
    }

    public g(zzagl zzaglVar, i1 i1Var, String str, String str2, ArrayList arrayList, ArrayList arrayList2, String str3, Boolean bool, h hVar, boolean z10, pe.o0 o0Var, z zVar, ArrayList arrayList3) {
        this.f28362a = zzaglVar;
        this.f28363b = i1Var;
        this.f28364c = str;
        this.f28365d = str2;
        this.f28366e = arrayList;
        this.f28367f = arrayList2;
        this.f28368i = str3;
        this.f28369p = bool;
        this.f28370q = hVar;
        this.f28371r = z10;
        this.f28372s = o0Var;
        this.f28373t = zVar;
        this.u = arrayList3;
    }
}
