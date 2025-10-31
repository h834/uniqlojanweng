package l7;

import com.fastretailing.data.account.entity.AccountLinkageResult;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* compiled from: LinkageLocal.kt */
/* loaded from: classes.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public AccountLinkageResult f22281a;

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        if (r3 != false) goto L15;
     */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ir.m a(boolean z10) {
        boolean z11;
        AccountLinkageResult accountLinkageResult = this.f22281a;
        if (accountLinkageResult != null) {
            if (z10) {
                String deviceId = accountLinkageResult.getDeviceId();
                if (deviceId != null && !kotlin.text.n.k(deviceId)) {
                    z11 = false;
                } else {
                    z11 = true;
                }
            }
            return wq.p.f(new Pair(Boolean.TRUE, this.f22281a));
        }
        return wq.p.f(new Pair(Boolean.FALSE, null));
    }
}
