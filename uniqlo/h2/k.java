package h2;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.provider.Settings;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import h2.d0;
import j2.a;
import java.util.ArrayList;

/* compiled from: DefaultRenderersFactory.java */
/* loaded from: classes.dex */
public final class k implements h1 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f15343a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.media3.exoplayer.mediacodec.b f15344b = new androidx.media3.exoplayer.mediacodec.b();

    /* renamed from: c, reason: collision with root package name */
    public boolean f15345c;

    public k(Context context) {
        this.f15343a = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0077, code lost:
    
        if (r8 != false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    @Override // h2.h1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final e1[] a(Handler handler, d0.b bVar, d0.b bVar2, d0.b bVar3, d0.b bVar4) {
        boolean z10;
        j2.a aVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new z2.b(this.f15343a, this.f15344b, this.f15345c, handler, bVar));
        DefaultAudioSink.e eVar = new DefaultAudioSink.e();
        IntentFilter intentFilter = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
        Context context = this.f15343a;
        Intent registerReceiver = context.registerReceiver(null, intentFilter);
        int i10 = d2.y.f11361a;
        boolean z11 = true;
        if (i10 >= 17) {
            String str = d2.y.f11363c;
            if ("Amazon".equals(str) || "Xiaomi".equals(str)) {
                z10 = true;
                if (!z10 && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) {
                    aVar = j2.a.f17674d;
                } else {
                    if (i10 >= 29) {
                        if (!d2.y.J(context)) {
                            if (i10 < 23 || !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                                z11 = false;
                            }
                        }
                        aVar = new j2.a(a.C0251a.a(), 8);
                    }
                    if (registerReceiver == null && registerReceiver.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 0) {
                        aVar = new j2.a(registerReceiver.getIntArrayExtra("android.media.extra.ENCODINGS"), registerReceiver.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
                    } else {
                        aVar = j2.a.f17673c;
                    }
                }
                aVar.getClass();
                eVar.f4440a = aVar;
                eVar.f4442c = false;
                eVar.f4443d = false;
                eVar.f4444e = 0;
                if (eVar.f4441b == null) {
                    eVar.f4441b = new DefaultAudioSink.g(new AudioProcessor[0]);
                }
                arrayList.add(new androidx.media3.exoplayer.audio.d(this.f15343a, this.f15344b, this.f15345c, handler, bVar2, new DefaultAudioSink(eVar)));
                arrayList.add(new v2.d(bVar3, handler.getLooper()));
                arrayList.add(new q2.c(bVar4, handler.getLooper()));
                arrayList.add(new a3.b());
                return (e1[]) arrayList.toArray(new e1[0]);
            }
        }
        z10 = false;
        if (!z10) {
        }
        if (i10 >= 29) {
        }
        if (registerReceiver == null) {
        }
        aVar = j2.a.f17673c;
        aVar.getClass();
        eVar.f4440a = aVar;
        eVar.f4442c = false;
        eVar.f4443d = false;
        eVar.f4444e = 0;
        if (eVar.f4441b == null) {
        }
        arrayList.add(new androidx.media3.exoplayer.audio.d(this.f15343a, this.f15344b, this.f15345c, handler, bVar2, new DefaultAudioSink(eVar)));
        arrayList.add(new v2.d(bVar3, handler.getLooper()));
        arrayList.add(new q2.c(bVar4, handler.getLooper()));
        arrayList.add(new a3.b());
        return (e1[]) arrayList.toArray(new e1[0]);
    }
}
