package m;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;

/* compiled from: ContextThemeWrapper.java */
/* loaded from: classes.dex */
public final class c extends ContextWrapper {

    /* renamed from: f, reason: collision with root package name */
    public static Configuration f22951f;

    /* renamed from: a, reason: collision with root package name */
    public int f22952a;

    /* renamed from: b, reason: collision with root package name */
    public Resources.Theme f22953b;

    /* renamed from: c, reason: collision with root package name */
    public LayoutInflater f22954c;

    /* renamed from: d, reason: collision with root package name */
    public Configuration f22955d;

    /* renamed from: e, reason: collision with root package name */
    public Resources f22956e;

    /* compiled from: ContextThemeWrapper.java */
    /* loaded from: classes.dex */
    public static class a {
        public static Context a(c cVar, Configuration configuration) {
            return cVar.createConfigurationContext(configuration);
        }
    }

    public c() {
        super(null);
    }

    public final void a(Configuration configuration) {
        if (this.f22956e == null) {
            if (this.f22955d == null) {
                this.f22955d = new Configuration(configuration);
                return;
            }
            throw new IllegalStateException("Override configuration has already been set");
        }
        throw new IllegalStateException("getResources() or getAssets() has already been called");
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        boolean z10;
        if (this.f22953b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f22953b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f22953b.setTo(theme);
            }
        }
        this.f22953b.applyStyle(this.f22952a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f22956e == null) {
            Configuration configuration = this.f22955d;
            if (configuration != null) {
                if (f22951f == null) {
                    Configuration configuration2 = new Configuration();
                    configuration2.fontScale = 0.0f;
                    f22951f = configuration2;
                }
                if (!configuration.equals(f22951f)) {
                    this.f22956e = a.a(this, this.f22955d).getResources();
                }
            }
            this.f22956e = super.getResources();
        }
        return this.f22956e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if ("layout_inflater".equals(str)) {
            if (this.f22954c == null) {
                this.f22954c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
            }
            return this.f22954c;
        }
        return getBaseContext().getSystemService(str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f22953b;
        if (theme != null) {
            return theme;
        }
        if (this.f22952a == 0) {
            this.f22952a = 2132017923;
        }
        b();
        return this.f22953b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i10) {
        if (this.f22952a != i10) {
            this.f22952a = i10;
            b();
        }
    }

    public c(Context context, int i10) {
        super(context);
        this.f22952a = i10;
    }

    public c(Context context, Resources.Theme theme) {
        super(context);
        this.f22953b = theme;
    }
}
