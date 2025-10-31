package m8;

import com.fastretailing.data.optout.account.entity.DeleteAccountBody;
import dr.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.s;

/* compiled from: LocalizationDataManagerImplV2.kt */
/* loaded from: classes.dex */
public final class d implements a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final f f23132a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final a8.f f23133b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final q8.a f23134c;

    public d(@NotNull f remote, @NotNull a8.f devicesDataManager, @NotNull q8.a accountPreferences) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        this.f23132a = remote;
        this.f23133b = devicesDataManager;
        this.f23134c = accountPreferences;
    }

    @Override // m8.a
    @NotNull
    public final r a(boolean z10) {
        String deviceHash = this.f23134c.b();
        if (deviceHash == null) {
            deviceHash = "";
        }
        f fVar = this.f23132a;
        fVar.getClass();
        Intrinsics.checkNotNullParameter(deviceHash, "deviceHash");
        DeleteAccountBody deleteAccountBody = new DeleteAccountBody(deviceHash);
        w7.b bVar = fVar.f23139b;
        return s.a(s.e(fVar.f23138a.a(deleteAccountBody, bVar.B0(), bVar.getLocale(), true), fVar.f23140c), this.f23133b, z10, new c(this));
    }
}
