package a1;

import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HiddenActivity.kt */
/* loaded from: classes.dex */
public final class j extends ms.j implements Function1<PendingIntent, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HiddenActivity f138a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f139b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(HiddenActivity hiddenActivity, int i10) {
        super(1);
        this.f138a = hiddenActivity;
        this.f139b = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(PendingIntent pendingIntent) {
        HiddenActivity hiddenActivity = this.f138a;
        PendingIntent result = pendingIntent;
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            hiddenActivity.f3061b = true;
            hiddenActivity.startIntentSenderForResult(result.getIntentSender(), this.f139b, null, 0, 0, 0, null);
        } catch (IntentSender.SendIntentException e10) {
            ResultReceiver resultReceiver = hiddenActivity.f3060a;
            Intrinsics.c(resultReceiver);
            hiddenActivity.a(resultReceiver, "CREATE_UNKNOWN", "During public key credential, found IntentSender failure on public key creation: " + e10.getMessage());
        }
        return Unit.f21786a;
    }
}
