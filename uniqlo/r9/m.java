package r9;

import android.os.Parcel;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r9.i;

/* compiled from: PaymentOnboardingViewModel.kt */
/* loaded from: classes.dex */
public final class m implements i.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f29545a;

    public m(i iVar) {
        this.f29545a = iVar;
    }

    @Override // r9.i.b
    public final void A() {
        this.f29545a.f29531q.c(y9.g.f36739a);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
    }
}
