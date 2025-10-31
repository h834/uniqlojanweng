package ob;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;
import androidx.annotation.NonNull;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final Context f25769a;

    public b(@NonNull Context context) {
        this.f25769a = context;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public final ApplicationInfo a(int i10, @NonNull String str) {
        return this.f25769a.getPackageManager().getApplicationInfo(str, i10);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public final PackageInfo b(int i10, @NonNull String str) {
        return this.f25769a.getPackageManager().getPackageInfo(str, i10);
    }

    public final boolean c() {
        int callingUid = Binder.getCallingUid();
        int myUid = Process.myUid();
        Context context = this.f25769a;
        if (callingUid == myUid) {
            return a.a(context);
        }
        String nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid());
        if (nameForUid != null) {
            return context.getPackageManager().isInstantApp(nameForUid);
        }
        return false;
    }
}
