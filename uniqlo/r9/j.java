package r9;

import android.os.Parcel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r9.i;

/* compiled from: PaymentOnboardingViewModel.kt */
/* loaded from: classes.dex */
public final class j implements i.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f29537a;

    public j(i iVar) {
        this.f29537a = iVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // r9.i.a
    public final void n(int i10) {
        List list;
        i iVar = this.f29537a;
        int i11 = iVar.f29534t;
        if (i11 != i10) {
            return;
        }
        b.Companion.getClass();
        list = b.allOnboardings;
        if (!((b) list.get(i11)).isLastPage()) {
            iVar.f29532r.c(y9.g.f36739a);
        }
        iVar.u = true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
    }
}
