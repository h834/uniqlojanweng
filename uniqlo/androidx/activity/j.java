package androidx.activity;

import android.content.Intent;
import android.content.IntentSender;
import androidx.activity.k;

/* compiled from: ComponentActivity.java */
/* loaded from: classes.dex */
public final class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2029a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IntentSender.SendIntentException f2030b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k.a f2031c;

    public j(k.a aVar, int i10, IntentSender.SendIntentException sendIntentException) {
        this.f2031c = aVar;
        this.f2029a = i10;
        this.f2030b = sendIntentException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2031c.a(this.f2029a, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.f2030b));
    }
}
