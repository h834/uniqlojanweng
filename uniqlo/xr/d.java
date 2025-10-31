package xr;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: BlurTask.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final ExecutorService f36374e = Executors.newCachedThreadPool();

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference<Context> f36375a;

    /* renamed from: b, reason: collision with root package name */
    public final b f36376b;

    /* renamed from: c, reason: collision with root package name */
    public final Bitmap f36377c;

    /* renamed from: d, reason: collision with root package name */
    public final a f36378d;

    /* compiled from: BlurTask.java */
    /* loaded from: classes2.dex */
    public interface a {
    }

    public d(ConstraintLayout constraintLayout, b bVar, e eVar) {
        this.f36376b = bVar;
        this.f36378d = eVar;
        this.f36375a = new WeakReference<>(constraintLayout.getContext());
        constraintLayout.setDrawingCacheEnabled(true);
        constraintLayout.destroyDrawingCache();
        constraintLayout.setDrawingCacheQuality(524288);
        this.f36377c = constraintLayout.getDrawingCache();
    }
}
