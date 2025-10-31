package h2;

import android.content.Context;
import android.content.Intent;
import android.util.Pair;
import androidx.media3.exoplayer.audio.a;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import androidx.media3.exoplayer.source.i;
import com.appsflyer.internal.AFb1rSDK;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.EnhancedIntentService;
import java.io.IOException;
import rt.h;
import se.h;
import yg.i;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class u0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15429a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15430b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15431c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15432d;

    public /* synthetic */ u0(int i10, Object obj, Object obj2, Object obj3) {
        this.f15429a = i10;
        this.f15430b = obj;
        this.f15431c = obj2;
        this.f15432d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f15429a;
        Object obj = this.f15432d;
        Object obj2 = this.f15431c;
        Object obj3 = this.f15430b;
        switch (i10) {
            case 0:
                Pair pair = (Pair) obj2;
                i2.a aVar = a1.this.h;
                int intValue = ((Integer) pair.first).intValue();
                i.b bVar = (i.b) pair.second;
                bVar.getClass();
                aVar.Q(intValue, bVar, (t2.k) obj);
                return;
            case 1:
                a.C0041a c0041a = (a.C0041a) obj3;
                c0041a.getClass();
                int i11 = d2.y.f11361a;
                androidx.media3.exoplayer.audio.a aVar2 = c0041a.f4469b;
                aVar2.getClass();
                aVar2.f((androidx.media3.common.i) obj2, (g) obj);
                return;
            case 2:
                ((AdsMediaSource.a) obj3).getClass();
                int i12 = AdsMediaSource.f5001s;
                throw null;
            case 3:
                ((AFb1rSDK) obj3).AFInAppEventType((Context) obj2, (Intent) obj);
                return;
            case 4:
                se.g gVar = (se.g) obj3;
                gVar.getClass();
                gVar.f30743a.execute(new i.q((Runnable) obj2, (h.b) obj));
                return;
            case 5:
                EnhancedIntentService.b((EnhancedIntentService) obj3, (Intent) obj2, (TaskCompletionSource) obj);
                return;
            case 6:
                xg.d dVar = (xg.d) obj3;
                rg.a aVar3 = xg.d.f35709z;
                dVar.getClass();
                i.b M = yg.i.M();
                M.s();
                yg.i.I((yg.i) M.f10483b, (yg.m) obj2);
                dVar.d(M, (yg.d) obj);
                return;
            default:
                rt.d dVar2 = (rt.d) obj2;
                rt.z zVar = (rt.z) obj;
                h.a aVar4 = h.a.this;
                if (aVar4.f30091b.h()) {
                    dVar2.b(aVar4, new IOException("Canceled"));
                    return;
                } else {
                    dVar2.a(aVar4, zVar);
                    return;
                }
        }
    }
}
