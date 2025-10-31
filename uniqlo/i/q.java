package i;

import android.content.Context;
import android.hardware.Camera;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Looper;
import android.util.Pair;
import androidx.appcompat.widget.d1;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.audio.a;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import androidx.media3.exoplayer.source.i;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.appsflyer.internal.AFi1cSDK;
import com.appsflyer.internal.AFi1hSDK;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.c0;
import d2.y;
import h2.a1;
import h5.r0;
import i.r;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import k7.b;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import n4.i;
import n4.k;
import p.b;
import r5.a;
import se.h;
import vi.d;
import wl.i1;
import z2.l;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16682a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16683b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16684c;

    public /* synthetic */ q(int i10, Object obj, Object obj2) {
        this.f16682a = i10;
        this.f16683b = obj;
        this.f16684c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        boolean z10 = true;
        String str = null;
        switch (this.f16682a) {
            case 0:
                r.a aVar = (r.a) this.f16683b;
                Runnable runnable = (Runnable) this.f16684c;
                aVar.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    aVar.a();
                }
            case 1:
                a1.a aVar2 = (a1.a) this.f16683b;
                Pair pair = (Pair) this.f16684c;
                aVar2.f15126b.h.G(((Integer) pair.first).intValue(), (i.b) pair.second);
                return;
            case 2:
                a.C0041a c0041a = (a.C0041a) this.f16683b;
                h2.f fVar = (h2.f) this.f16684c;
                c0041a.getClass();
                synchronized (fVar) {
                }
                androidx.media3.exoplayer.audio.a aVar3 = c0041a.f4469b;
                int i10 = y.f11361a;
                aVar3.m(fVar);
                return;
            case 3:
                a.C0041a c0041a2 = (a.C0041a) this.f16683b;
                String str2 = (String) this.f16684c;
                c0041a2.getClass();
                int i11 = y.f11361a;
                c0041a2.f4469b.h(str2);
                return;
            case 4:
                AudioTrack audioTrack = (AudioTrack) this.f16683b;
                d2.d dVar = (d2.d) this.f16684c;
                Object obj = DefaultAudioSink.f4409d0;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    dVar.a();
                    synchronized (DefaultAudioSink.f4409d0) {
                        int i12 = DefaultAudioSink.f4410f0 - 1;
                        DefaultAudioSink.f4410f0 = i12;
                        if (i12 == 0) {
                            DefaultAudioSink.e0.shutdown();
                            DefaultAudioSink.e0 = null;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    dVar.a();
                    synchronized (DefaultAudioSink.f4409d0) {
                        int i13 = DefaultAudioSink.f4410f0 - 1;
                        DefaultAudioSink.f4410f0 = i13;
                        if (i13 == 0) {
                            DefaultAudioSink.e0.shutdown();
                            DefaultAudioSink.e0 = null;
                        }
                        throw th2;
                    }
                }
            case 5:
                b.a aVar4 = (b.a) this.f16683b;
                ((androidx.media3.exoplayer.drm.b) this.f16684c).S(aVar4.f4653a, aVar4.f4654b);
                return;
            case 6:
                ((AdsMediaSource.a) this.f16683b).getClass();
                int i14 = AdsMediaSource.f5001s;
                throw null;
            case 7:
                l.a aVar5 = (l.a) this.f16683b;
                h2.f fVar2 = (h2.f) this.f16684c;
                aVar5.getClass();
                int i15 = y.f11361a;
                aVar5.f37956b.s(fVar2);
                return;
            case 8:
                l.a aVar6 = (l.a) this.f16683b;
                String str3 = (String) this.f16684c;
                aVar6.getClass();
                int i16 = y.f11361a;
                aVar6.f37956b.d(str3);
                return;
            case 9:
                ProfileInstallerInitializer profileInstallerInitializer = (ProfileInstallerInitializer) this.f16683b;
                Context context = (Context) this.f16684c;
                profileInstallerInitializer.getClass();
                ProfileInstallerInitializer.b.a(Looper.getMainLooper()).postDelayed(new d1(context, 7), new Random().nextInt(Math.max(CloseCodes.NORMAL_CLOSURE, 1)) + 5000);
                return;
            case 10:
                n4.k this$0 = (n4.k) this.f16683b;
                String[] tables = (String[]) this.f16684c;
                int i17 = k.b.f24031b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(tables, "$tables");
                n4.i iVar = this$0.f24022b;
                String[] tables2 = (String[]) Arrays.copyOf(tables, tables.length);
                iVar.getClass();
                Intrinsics.checkNotNullParameter(tables2, "tables");
                synchronized (iVar.f24007j) {
                    Iterator<Map.Entry<i.c, i.d>> it = iVar.f24007j.iterator();
                    while (true) {
                        b.e eVar = (b.e) it;
                        if (eVar.hasNext()) {
                            Map.Entry entry = (Map.Entry) eVar.next();
                            Intrinsics.checkNotNullExpressionValue(entry, "(observer, wrapper)");
                            i.c cVar = (i.c) entry.getKey();
                            i.d dVar2 = (i.d) entry.getValue();
                            cVar.getClass();
                            if (!(cVar instanceof k.a)) {
                                dVar2.b(tables2);
                            }
                        } else {
                            Unit unit = Unit.f21786a;
                        }
                    }
                }
                return;
            case 11:
                r0 r0Var = (r0) this.f16683b;
                ce.e eVar2 = (ce.e) this.f16684c;
                if (r0Var.f15543x.f29015a instanceof a.b) {
                    eVar2.cancel(true);
                    return;
                }
                return;
            case 12:
                ((AFi1cSDK) this.f16683b).AFKeystoreWrapper((Runnable) this.f16684c);
                return;
            case 13:
                AFi1hSDK.a((AFi1hSDK) this.f16683b, (Context) this.f16684c);
                return;
            case 14:
                Runnable runnable2 = (Runnable) this.f16684c;
                h.b bVar = (h.b) this.f16683b;
                try {
                    runnable2.run();
                    se.h.this.o(null);
                    return;
                } catch (Exception e10) {
                    se.h.this.p(e10);
                    return;
                }
            case 15:
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f16683b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f16684c;
                c0 c0Var = FirebaseMessaging.f9928l;
                firebaseMessaging.getClass();
                try {
                    taskCompletionSource.setResult(firebaseMessaging.a());
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(e11);
                    return;
                }
            case 16:
                vi.c cVar2 = (vi.c) this.f16683b;
                vi.k kVar = (vi.k) this.f16684c;
                vi.d dVar3 = cVar2.f33454c;
                Camera camera = dVar3.f33469a;
                if (camera != null && dVar3.f33473e) {
                    d.a aVar7 = dVar3.f33480m;
                    aVar7.f33481a = kVar;
                    camera.setOneShotPreviewCallback(aVar7);
                    return;
                }
                return;
            case 17:
                i1 this$02 = (i1) this.f16683b;
                hm.g item = (hm.g) this.f16684c;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(item, "$item");
                this$02.K(item, gm.a.REPORT_ABUSE);
                return;
            default:
                Uri uri = (Uri) this.f16683b;
                dp.s this$03 = (dp.s) this.f16684c;
                Intrinsics.checkNotNullParameter(uri, "$uri");
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                if (!Intrinsics.a(uri.getPathSegments().get(3), "undefined")) {
                    if (uri.getQueryParameter("colorCode") == null && uri.getQueryParameter("sizeCode") == null && uri.getQueryParameter("pldCode") == null) {
                        z10 = false;
                    }
                    if (z10) {
                        String queryParameter4 = uri.getQueryParameter("colorCode");
                        this$03.getClass();
                        queryParameter = an.k.c(queryParameter4);
                    } else {
                        queryParameter = uri.getQueryParameter("colorDisplayCode");
                    }
                    String str4 = queryParameter;
                    if (z10) {
                        String queryParameter5 = uri.getQueryParameter("sizeCode");
                        this$03.getClass();
                        queryParameter2 = an.k.c(queryParameter5);
                    } else {
                        queryParameter2 = uri.getQueryParameter("sizeDisplayCode");
                    }
                    String str5 = queryParameter2;
                    if (z10) {
                        String queryParameter6 = uri.getQueryParameter("pldCode");
                        this$03.getClass();
                        queryParameter3 = an.k.c(queryParameter6);
                    } else {
                        queryParameter3 = uri.getQueryParameter("pldDisplayCode");
                    }
                    String str6 = queryParameter3;
                    if (this$03.h.f20612c == b.f.V2) {
                        if (uri.getPathSegments().size() > 4) {
                            str = uri.getPathSegments().get(4);
                        } else {
                            str = "00";
                        }
                    }
                    fn.a aVar8 = this$03.f12241d;
                    String str7 = uri.getPathSegments().get(3);
                    uri.getQueryParameter("mode");
                    String queryParameter7 = uri.getQueryParameter("category");
                    String queryParameter8 = uri.getQueryParameter("alterationType");
                    String queryParameter9 = uri.getQueryParameter("alterationLength");
                    Intrinsics.c(str7);
                    fn.a.z(aVar8, str7, str4, str5, str6, null, queryParameter7, null, str, queryParameter8, queryParameter9, false, null, 12464);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ q(Runnable runnable, h.b bVar) {
        this.f16682a = 14;
        this.f16684c = runnable;
        this.f16683b = bVar;
    }
}
