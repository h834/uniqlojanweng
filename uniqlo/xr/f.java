package xr;

import android.content.Context;
import android.view.View;

/* compiled from: Blurry.java */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f36381a = 0;

    /* compiled from: Blurry.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final View f36382a;

        /* renamed from: b, reason: collision with root package name */
        public final Context f36383b;

        /* renamed from: c, reason: collision with root package name */
        public final b f36384c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f36385d;

        public a(Context context) {
            this.f36383b = context;
            View view = new View(context);
            this.f36382a = view;
            int i10 = f.f36381a;
            view.setTag("f");
            this.f36384c = new b();
        }
    }
}
