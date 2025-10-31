package fb;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.internal.common.zzd;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class k extends zau {

    /* renamed from: a, reason: collision with root package name */
    public final Context f13702a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f13703b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k(e eVar, Context context) {
        super(r1);
        Looper myLooper;
        this.f13703b = eVar;
        if (Looper.myLooper() == null) {
            myLooper = Looper.getMainLooper();
        } else {
            myLooper = Looper.myLooper();
        }
        this.f13702a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        PendingIntent activity;
        int i10 = message.what;
        boolean z10 = true;
        if (i10 != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i10);
            return;
        }
        e eVar = this.f13703b;
        Context context = this.f13702a;
        int b9 = eVar.b(context);
        AtomicBoolean atomicBoolean = h.f13692a;
        if (b9 != 1 && b9 != 2 && b9 != 3 && b9 != 9) {
            z10 = false;
        }
        if (z10) {
            Intent a10 = eVar.a(b9, context, "n");
            if (a10 == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(context, 0, a10, zzd.zza | 134217728);
            }
            eVar.g(context, b9, activity);
        }
    }
}
