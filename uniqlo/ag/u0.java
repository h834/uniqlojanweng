package ag;

import android.app.Application;
import android.content.SharedPreferences;

/* compiled from: SharedPreferencesUtils.java */
/* loaded from: classes2.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public final fe.f f962a;

    public u0(fe.f fVar) {
        this.f962a = fVar;
    }

    public final boolean a(String str, boolean z10) {
        fe.f fVar = this.f962a;
        fVar.a();
        SharedPreferences sharedPreferences = ((Application) fVar.f13782a).getSharedPreferences("com.google.firebase.inappmessaging", 0);
        if (sharedPreferences.contains(str)) {
            return sharedPreferences.getBoolean(str, z10);
        }
        b(str, z10);
        return z10;
    }

    public final void b(String str, boolean z10) {
        fe.f fVar = this.f962a;
        fVar.a();
        SharedPreferences.Editor edit = ((Application) fVar.f13782a).getSharedPreferences("com.google.firebase.inappmessaging", 0).edit();
        edit.putBoolean(str, z10);
        edit.apply();
    }
}
