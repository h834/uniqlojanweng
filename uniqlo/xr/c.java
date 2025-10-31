package xr;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import xr.d;
import xr.f;

/* compiled from: BlurTask.java */
/* loaded from: classes2.dex */
public final class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f36371a;

    /* compiled from: BlurTask.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f36372a;

        public a(Context context) {
            this.f36372a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            d dVar = c.this.f36371a;
            d.a aVar = dVar.f36378d;
            Bitmap a10 = xr.a.a(this.f36372a, dVar.f36377c, dVar.f36376b);
            e eVar = (e) aVar;
            eVar.getClass();
            ViewGroup viewGroup = eVar.f36379a;
            Resources resources = viewGroup.getResources();
            f.a aVar2 = eVar.f36380b;
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, xr.a.a(aVar2.f36383b, a10, aVar2.f36384c));
            View view = aVar2.f36382a;
            view.setBackground(bitmapDrawable);
            viewGroup.addView(view);
        }
    }

    public c(d dVar) {
        this.f36371a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar = this.f36371a;
        Context context = dVar.f36375a.get();
        if (dVar.f36378d != null) {
            new Handler(Looper.getMainLooper()).post(new a(context));
        }
    }
}
