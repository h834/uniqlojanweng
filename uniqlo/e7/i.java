package e7;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import h7.j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: ViewTarget.java */
@Deprecated
/* loaded from: classes.dex */
public abstract class i<T extends View, Z> extends e7.a<Z> {

    /* renamed from: b, reason: collision with root package name */
    public final T f12562b;

    /* renamed from: c, reason: collision with root package name */
    public final a f12563c;

    /* compiled from: ViewTarget.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: d, reason: collision with root package name */
        public static Integer f12564d;

        /* renamed from: a, reason: collision with root package name */
        public final View f12565a;

        /* renamed from: b, reason: collision with root package name */
        public final ArrayList f12566b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        public ViewTreeObserverOnPreDrawListenerC0174a f12567c;

        /* compiled from: ViewTarget.java */
        /* renamed from: e7.i$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserverOnPreDrawListenerC0174a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a, reason: collision with root package name */
            public final WeakReference<a> f12568a;

            public ViewTreeObserverOnPreDrawListenerC0174a(@NonNull a aVar) {
                this.f12568a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                boolean z10;
                boolean z11;
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f12568a.get();
                if (aVar != null) {
                    ArrayList arrayList = aVar.f12566b;
                    if (!arrayList.isEmpty()) {
                        int c10 = aVar.c();
                        int b9 = aVar.b();
                        boolean z12 = false;
                        if (c10 <= 0 && c10 != Integer.MIN_VALUE) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        if (z10) {
                            if (b9 <= 0 && b9 != Integer.MIN_VALUE) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            if (z11) {
                                z12 = true;
                            }
                        }
                        if (z12) {
                            Iterator it = new ArrayList(arrayList).iterator();
                            while (it.hasNext()) {
                                ((g) it.next()).a(c10, b9);
                            }
                            ViewTreeObserver viewTreeObserver = aVar.f12565a.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.removeOnPreDrawListener(aVar.f12567c);
                            }
                            aVar.f12567c = null;
                            arrayList.clear();
                        }
                    }
                }
                return true;
            }
        }

        public a(@NonNull View view) {
            this.f12565a = view;
        }

        public final int a(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            View view = this.f12565a;
            if (!view.isLayoutRequested() && i11 == -2) {
                if (Log.isLoggable("ViewTarget", 4)) {
                    Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
                }
                Context context = view.getContext();
                if (f12564d == null) {
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    j.b(windowManager);
                    Display defaultDisplay = windowManager.getDefaultDisplay();
                    Point point = new Point();
                    defaultDisplay.getSize(point);
                    f12564d = Integer.valueOf(Math.max(point.x, point.y));
                }
                return f12564d.intValue();
            }
            return 0;
        }

        public final int b() {
            int i10;
            View view = this.f12565a;
            int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                i10 = layoutParams.height;
            } else {
                i10 = 0;
            }
            return a(view.getHeight(), i10, paddingBottom);
        }

        public final int c() {
            int i10;
            View view = this.f12565a;
            int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                i10 = layoutParams.width;
            } else {
                i10 = 0;
            }
            return a(view.getWidth(), i10, paddingRight);
        }
    }

    public i(@NonNull T t7) {
        j.b(t7);
        this.f12562b = t7;
        this.f12563c = new a(t7);
    }

    @Override // e7.h
    public final void b(@NonNull g gVar) {
        this.f12563c.f12566b.remove(gVar);
    }

    @Override // e7.h
    public final void e(@NonNull g gVar) {
        boolean z10;
        boolean z11;
        a aVar = this.f12563c;
        int c10 = aVar.c();
        int b9 = aVar.b();
        boolean z12 = false;
        if (c10 <= 0 && c10 != Integer.MIN_VALUE) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            if (b9 <= 0 && b9 != Integer.MIN_VALUE) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                z12 = true;
            }
        }
        if (z12) {
            gVar.a(c10, b9);
            return;
        }
        ArrayList arrayList = aVar.f12566b;
        if (!arrayList.contains(gVar)) {
            arrayList.add(gVar);
        }
        if (aVar.f12567c == null) {
            ViewTreeObserver viewTreeObserver = aVar.f12565a.getViewTreeObserver();
            a.ViewTreeObserverOnPreDrawListenerC0174a viewTreeObserverOnPreDrawListenerC0174a = new a.ViewTreeObserverOnPreDrawListenerC0174a(aVar);
            aVar.f12567c = viewTreeObserverOnPreDrawListenerC0174a;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0174a);
        }
    }

    @Override // e7.a, e7.h
    public final d7.b i() {
        Object tag = this.f12562b.getTag(R.id.glide_custom_view_target_tag);
        if (tag != null) {
            if (tag instanceof d7.b) {
                return (d7.b) tag;
            }
            throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
        }
        return null;
    }

    @Override // e7.a, e7.h
    public void j(Drawable drawable) {
        a aVar = this.f12563c;
        ViewTreeObserver viewTreeObserver = aVar.f12565a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(aVar.f12567c);
        }
        aVar.f12567c = null;
        aVar.f12566b.clear();
    }

    @Override // e7.a, e7.h
    public final void k(d7.g gVar) {
        this.f12562b.setTag(R.id.glide_custom_view_target_tag, gVar);
    }

    public final String toString() {
        return "Target for: " + this.f12562b;
    }
}
