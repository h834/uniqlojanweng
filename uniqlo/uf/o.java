package uf;

import android.os.CountDownTimer;
import uf.p;

/* compiled from: RenewableTimer.java */
/* loaded from: classes2.dex */
public final class o extends CountDownTimer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p.a f32538a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(long j10, p.a aVar) {
        super(j10, 1000L);
        this.f32538a = aVar;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        this.f32538a.a();
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j10) {
    }
}
