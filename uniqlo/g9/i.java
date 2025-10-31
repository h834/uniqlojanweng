package g9;

import android.os.CountDownTimer;

/* compiled from: PaymentHelper.kt */
/* loaded from: classes.dex */
public final class i extends CountDownTimer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f14700a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(long j10, h hVar) {
        super(j10, 1000L);
        this.f14700a = hVar;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        h hVar = this.f14700a;
        hVar.f14699g = 3;
        hVar.f14693a.G.c(Boolean.FALSE);
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j10) {
    }
}
