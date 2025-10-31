package hb;

import android.content.Context;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.common.internal.v;
import com.google.android.gms.internal.base.zac;
import com.google.android.gms.tasks.TaskCompletionSource;
import dt.i;
import ff.g;
import ff.k;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import np.o1;
import org.json.JSONObject;
import vb.m;
import vb.n;
import yb.a2;
import yb.c1;
import yb.d2;
import yb.e6;
import yb.i1;
import yb.r0;
import yb.s5;
import yb.w0;
import yb.x2;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public /* synthetic */ class b implements p, com.google.android.gms.common.api.internal.d, x2, c1, od.c, o1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15763a;

    /* renamed from: b, reason: collision with root package name */
    public Object f15764b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.p
    public final void accept(Object obj, Object obj2) {
        com.google.android.gms.common.api.a aVar = d.f15765a;
        a aVar2 = (a) ((e) obj).getService();
        v vVar = (v) this.f15764b;
        Parcel zaa = aVar2.zaa();
        zac.zac(zaa, vVar);
        aVar2.zad(1, zaa);
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override // np.o1
    public final void b() {
        ((AtomicLong) this.f15764b).getAndAdd(1L);
    }

    @Override // yb.c1
    public final void c(String str, int i10, Throwable th2, byte[] bArr, Map map) {
        ((s5) this.f15764b).D(str, i10, th2, bArr, map);
    }

    public final ff.c d(JSONObject jSONObject) {
        g kVar;
        int i10 = jSONObject.getInt("settings_version");
        if (i10 != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i10 + ". Using default settings values.", null);
            kVar = new ff.a();
        } else {
            kVar = new k();
        }
        return kVar.a((i) this.f15764b, jSONObject);
    }

    public final yb.e e() {
        return ((d2) this.f15764b).f36892i;
    }

    public final r0 f() {
        return ((d2) this.f15764b).u;
    }

    public final i1 g() {
        i1 i1Var = ((d2) this.f15764b).f36893p;
        d2.c(i1Var);
        return i1Var;
    }

    public final e6 h() {
        e6 e6Var = ((d2) this.f15764b).f36897t;
        d2.c(e6Var);
        return e6Var;
    }

    public void i() {
        a2 a2Var = ((d2) this.f15764b).f36895r;
        d2.d(a2Var);
        a2Var.i();
    }

    @Override // com.google.android.gms.common.api.internal.d
    public final void setResult(Object obj) {
        Status status = ((n) obj).f33299a;
        boolean z10 = false;
        if (status.X()) {
            ((TaskCompletionSource) this.f15764b).setResult(new m(0));
            return;
        }
        if (status.f8492c != null) {
            z10 = true;
        }
        if (z10) {
            ((TaskCompletionSource) this.f15764b).setException(new ResolvableApiException(status));
        } else {
            ((TaskCompletionSource) this.f15764b).setException(new ApiException(status));
        }
    }

    public final String toString() {
        switch (this.f15763a) {
            case 7:
                return ((URL) this.f15764b).toString();
            default:
                return super.toString();
        }
    }

    @Override // yb.x2, od.c
    public final Context zza() {
        return ((d2) this.f15764b).f36886a;
    }

    @Override // yb.x2
    public final mb.c zzb() {
        return ((d2) this.f15764b).f36898v;
    }

    @Override // yb.x2
    public final o1.d zzd() {
        return ((d2) this.f15764b).f36891f;
    }

    @Override // yb.x2
    public final w0 zzj() {
        w0 w0Var = ((d2) this.f15764b).f36894q;
        d2.d(w0Var);
        return w0Var;
    }

    @Override // yb.x2
    public final a2 zzl() {
        a2 a2Var = ((d2) this.f15764b).f36895r;
        d2.d(a2Var);
        return a2Var;
    }

    public /* synthetic */ b(Object obj, int i10) {
        this.f15763a = i10;
        this.f15764b = obj;
    }

    public b(d2 d2Var) {
        this.f15763a = 2;
        r.j(d2Var);
        this.f15764b = d2Var;
    }

    @Override // od.c
    public final Object zza() {
        nd.g gVar = (nd.g) ((od.c) this.f15764b).zza();
        if (gVar != null) {
            return gVar;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public b(int i10) {
        this.f15763a = i10;
        if (i10 != 10) {
            this.f15764b = ni.a.f24435e;
        } else {
            this.f15764b = new AtomicLong();
        }
    }
}
