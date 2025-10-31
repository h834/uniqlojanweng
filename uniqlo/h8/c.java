package h8;

import android.os.Looper;
import com.google.android.gms.common.api.internal.j;
import com.google.android.gms.common.api.internal.k;
import com.google.android.gms.common.api.internal.o;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.api.internal.t0;
import com.google.android.gms.common.api.internal.u0;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.internal.location.zzbe;
import com.google.android.gms.internal.location.zzbf;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.TaskCompletionSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import vb.e;
import vb.i;
import vb.m;
import vb.u;

/* compiled from: LocationDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class c extends j implements Function1<m, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f15622a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LocationRequest f15623b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, LocationRequest locationRequest) {
        super(1);
        this.f15622a = dVar;
        this.f15623b = locationRequest;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(m mVar) {
        d dVar = this.f15622a;
        final e eVar = dVar.f15627d;
        if (eVar != null) {
            LocationRequest locationRequest = this.f15623b;
            b bVar = dVar.f15628e;
            if (bVar != null) {
                final zzbf zzc = zzbf.zzc(null, locationRequest);
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    final com.google.android.gms.common.api.internal.j a10 = k.a(myLooper, bVar, i.class.getSimpleName());
                    final u uVar = new u(eVar, a10);
                    p pVar = new p() { // from class: vb.t
                        @Override // com.google.android.gms.common.api.internal.p
                        public final void accept(Object obj, Object obj2) {
                            e eVar2 = e.this;
                            x xVar = uVar;
                            com.google.android.gms.common.api.internal.j jVar = a10;
                            ((zzbe) obj).zzB(zzc, jVar, new w((TaskCompletionSource) obj2, new f5.c(eVar2, xVar, jVar)));
                        }
                    };
                    o.a aVar = new o.a();
                    aVar.f8603a = pVar;
                    aVar.f8604b = uVar;
                    aVar.f8605c = a10;
                    aVar.f8606d = 2436;
                    j.a aVar2 = a10.f8575c;
                    r.k(aVar2, "Key must not be null");
                    eVar.doRegisterEventListener(new o(new t0(aVar, aVar.f8605c, aVar.f8606d), new u0(aVar, aVar2)));
                    return Unit.f21786a;
                }
                throw new IllegalStateException();
            }
            Intrinsics.k("locationCallback");
            throw null;
        }
        Intrinsics.k("locationClient");
        throw null;
    }
}
