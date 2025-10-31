package zi;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.provider.Settings;
import com.queue_it.androidsdk.QueueActivity;

/* compiled from: QueueITWaitingRoomView.java */
/* loaded from: classes2.dex */
public final class q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f38469a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f38470b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f38471c;

    public q(r rVar, t tVar, String str) {
        this.f38471c = rVar;
        this.f38469a = tVar;
        this.f38470b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t tVar = this.f38469a;
        String str = tVar.f38491a;
        r rVar = this.f38471c;
        z1.a a10 = z1.a.a((Context) rVar.f38472a.f15764b);
        a10.b(rVar.f38476e, new IntentFilter("on-queue-passed"));
        a10.b(rVar.f38478g, new IntentFilter("on-changed-queue-url"));
        a10.b(rVar.f38481k, new IntentFilter("queue-activity-closed"));
        a10.b(rVar.h, new IntentFilter("queue-user-exited"));
        a10.b(rVar.f38477f, new IntentFilter("on-queue-error"));
        a10.b(rVar.f38479i, new IntentFilter("on-webview-close"));
        a10.b(rVar.f38480j, new IntentFilter("on-session-restart"));
        Context context = rVar.f38475d;
        Intent intent = new Intent(context, (Class<?>) QueueActivity.class);
        intent.putExtra("queueUrl", str);
        intent.putExtra("targetUrl", tVar.f38492b);
        intent.putExtra("webViewUserAgent", this.f38470b);
        intent.putExtra("userId", Settings.Secure.getString(context.getContentResolver(), "android_id"));
        intent.putExtra("options", rVar.f38474c);
        context.startActivity(intent);
    }
}
