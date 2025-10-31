package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import androidx.annotation.NonNull;
import java.io.PrintWriter;

/* compiled from: FragmentHostCallback.java */
/* loaded from: classes.dex */
public abstract class a0<E> extends x {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f3338a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final Context f3339b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final Handler f3340c;

    /* renamed from: d, reason: collision with root package name */
    public final i0 f3341d;

    public a0(@NonNull v vVar) {
        Handler handler = new Handler();
        this.f3341d = new i0();
        this.f3338a = vVar;
        if (vVar != null) {
            this.f3339b = vVar;
            this.f3340c = handler;
            return;
        }
        throw new NullPointerException("context == null");
    }

    public abstract void g(@NonNull PrintWriter printWriter, String[] strArr);

    public abstract v h();

    @NonNull
    public abstract LayoutInflater i();

    public abstract boolean j(@NonNull String str);

    public abstract void k();
}
