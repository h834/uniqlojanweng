package uf;

import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* compiled from: FiamImageLoader.java */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.j f32512a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f32513b = new HashMap();

    /* compiled from: FiamImageLoader.java */
    /* loaded from: classes2.dex */
    public static abstract class a extends e7.c<Drawable> {

        /* renamed from: d, reason: collision with root package name */
        public ImageView f32514d;

        @Override // e7.h
        public final void d(@NonNull Object obj, f7.b bVar) {
            Drawable drawable = (Drawable) obj;
            mp.t.x("Downloading Image Success!!!");
            ImageView imageView = this.f32514d;
            if (imageView != null) {
                imageView.setImageDrawable(drawable);
            }
            l();
        }

        @Override // e7.c, e7.h
        public final void f(Drawable drawable) {
            mp.t.x("Downloading Image Failed");
            ImageView imageView = this.f32514d;
            if (imageView != null) {
                imageView.setImageDrawable(drawable);
            }
            new Exception("Image loading failed!");
            sf.d dVar = (sf.d) this;
            mp.t.C("Image download failure ");
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = dVar.f30781i;
            if (onGlobalLayoutListener != null) {
                dVar.f30779e.d().getViewTreeObserver().removeGlobalOnLayoutListener(onGlobalLayoutListener);
            }
            sf.a aVar = dVar.f30782p;
            p pVar = aVar.f30761d;
            CountDownTimer countDownTimer = pVar.f32539a;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                pVar.f32539a = null;
            }
            p pVar2 = aVar.f30762e;
            CountDownTimer countDownTimer2 = pVar2.f32539a;
            if (countDownTimer2 != null) {
                countDownTimer2.cancel();
                pVar2.f32539a = null;
            }
            aVar.f30767r = null;
            aVar.f30768s = null;
        }

        @Override // e7.h
        public final void j(Drawable drawable) {
            mp.t.x("Downloading Image Cleared");
            ImageView imageView = this.f32514d;
            if (imageView != null) {
                imageView.setImageDrawable(drawable);
            }
            l();
        }

        public abstract void l();
    }

    /* compiled from: FiamImageLoader.java */
    /* loaded from: classes2.dex */
    public class b {

        /* renamed from: a, reason: collision with root package name */
        public a f32515a;

        /* renamed from: b, reason: collision with root package name */
        public String f32516b;

        public b(com.bumptech.glide.i<Drawable> iVar) {
        }

        public final void a() {
            Set hashSet;
            if (this.f32515a != null && !TextUtils.isEmpty(this.f32516b)) {
                synchronized (f.this.f32513b) {
                    if (f.this.f32513b.containsKey(this.f32516b)) {
                        hashSet = (Set) f.this.f32513b.get(this.f32516b);
                    } else {
                        hashSet = new HashSet();
                        f.this.f32513b.put(this.f32516b, hashSet);
                    }
                    if (!hashSet.contains(this.f32515a)) {
                        hashSet.add(this.f32515a);
                    }
                }
            }
        }
    }

    public f(com.bumptech.glide.j jVar) {
        this.f32512a = jVar;
    }
}
