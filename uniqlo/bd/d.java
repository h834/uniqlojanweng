package bd;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import l0.f;

/* compiled from: TextAppearance.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final ColorStateList f6707a;

    /* renamed from: b, reason: collision with root package name */
    public final String f6708b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6709c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6710d;

    /* renamed from: e, reason: collision with root package name */
    public final float f6711e;

    /* renamed from: f, reason: collision with root package name */
    public final float f6712f;

    /* renamed from: g, reason: collision with root package name */
    public final float f6713g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final float f6714i;

    /* renamed from: j, reason: collision with root package name */
    public ColorStateList f6715j;

    /* renamed from: k, reason: collision with root package name */
    public float f6716k;

    /* renamed from: l, reason: collision with root package name */
    public final int f6717l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6718m = false;

    /* renamed from: n, reason: collision with root package name */
    public Typeface f6719n;

    /* compiled from: TextAppearance.java */
    /* loaded from: classes2.dex */
    public class a extends f.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.datastore.preferences.protobuf.f f6720a;

        public a(androidx.datastore.preferences.protobuf.f fVar) {
            this.f6720a = fVar;
        }

        @Override // l0.f.e
        public final void c(int i10) {
            d.this.f6718m = true;
            this.f6720a.k(i10);
        }

        @Override // l0.f.e
        public final void d(@NonNull Typeface typeface) {
            d dVar = d.this;
            dVar.f6719n = Typeface.create(typeface, dVar.f6709c);
            dVar.f6718m = true;
            this.f6720a.o(dVar.f6719n, false);
        }
    }

    public d(@NonNull Context context, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, ac.g.R);
        this.f6716k = obtainStyledAttributes.getDimension(0, 0.0f);
        this.f6715j = c.a(context, obtainStyledAttributes, 3);
        c.a(context, obtainStyledAttributes, 4);
        c.a(context, obtainStyledAttributes, 5);
        this.f6709c = obtainStyledAttributes.getInt(2, 0);
        this.f6710d = obtainStyledAttributes.getInt(1, 1);
        int i11 = obtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f6717l = obtainStyledAttributes.getResourceId(i11, 0);
        this.f6708b = obtainStyledAttributes.getString(i11);
        obtainStyledAttributes.getBoolean(14, false);
        this.f6707a = c.a(context, obtainStyledAttributes, 6);
        this.f6711e = obtainStyledAttributes.getFloat(7, 0.0f);
        this.f6712f = obtainStyledAttributes.getFloat(8, 0.0f);
        this.f6713g = obtainStyledAttributes.getFloat(9, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i10, ac.g.H);
        this.h = obtainStyledAttributes2.hasValue(0);
        this.f6714i = obtainStyledAttributes2.getFloat(0, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        Typeface typeface = this.f6719n;
        int i10 = this.f6709c;
        if (typeface == null && (str = this.f6708b) != null) {
            this.f6719n = Typeface.create(str, i10);
        }
        if (this.f6719n == null) {
            int i11 = this.f6710d;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        this.f6719n = Typeface.DEFAULT;
                    } else {
                        this.f6719n = Typeface.MONOSPACE;
                    }
                } else {
                    this.f6719n = Typeface.SERIF;
                }
            } else {
                this.f6719n = Typeface.SANS_SERIF;
            }
            this.f6719n = Typeface.create(this.f6719n, i10);
        }
    }

    @NonNull
    public final Typeface b(@NonNull Context context) {
        Typeface a10;
        if (this.f6718m) {
            return this.f6719n;
        }
        if (!context.isRestricted()) {
            try {
                int i10 = this.f6717l;
                ThreadLocal<TypedValue> threadLocal = l0.f.f22010a;
                if (context.isRestricted()) {
                    a10 = null;
                } else {
                    a10 = l0.f.a(context, i10, new TypedValue(), 0, null, false, false);
                }
                this.f6719n = a10;
                if (a10 != null) {
                    this.f6719n = Typeface.create(a10, this.f6709c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e10) {
                Log.d("TextAppearance", "Error loading font " + this.f6708b, e10);
            }
        }
        a();
        this.f6718m = true;
        return this.f6719n;
    }

    public final void c(@NonNull Context context, @NonNull androidx.datastore.preferences.protobuf.f fVar) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i10 = this.f6717l;
        if (i10 == 0) {
            this.f6718m = true;
        }
        if (this.f6718m) {
            fVar.o(this.f6719n, true);
            return;
        }
        try {
            a aVar = new a(fVar);
            ThreadLocal<TypedValue> threadLocal = l0.f.f22010a;
            if (context.isRestricted()) {
                aVar.a(-4);
            } else {
                l0.f.a(context, i10, new TypedValue(), 0, aVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f6718m = true;
            fVar.k(1);
        } catch (Exception e10) {
            Log.d("TextAppearance", "Error loading font " + this.f6708b, e10);
            this.f6718m = true;
            fVar.k(-3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(Context context) {
        Typeface typeface;
        int i10 = this.f6717l;
        if (i10 != 0) {
            ThreadLocal<TypedValue> threadLocal = l0.f.f22010a;
            if (!context.isRestricted()) {
                typeface = l0.f.a(context, i10, new TypedValue(), 0, null, false, true);
                if (typeface == null) {
                    return true;
                }
                return false;
            }
        }
        typeface = null;
        if (typeface == null) {
        }
    }

    public final void e(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull androidx.datastore.preferences.protobuf.f fVar) {
        int i10;
        int i11;
        f(context, textPaint, fVar);
        ColorStateList colorStateList = this.f6715j;
        if (colorStateList != null) {
            i10 = colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor());
        } else {
            i10 = -16777216;
        }
        textPaint.setColor(i10);
        ColorStateList colorStateList2 = this.f6707a;
        if (colorStateList2 != null) {
            i11 = colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor());
        } else {
            i11 = 0;
        }
        textPaint.setShadowLayer(this.f6713g, this.f6711e, this.f6712f, i11);
    }

    public final void f(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull androidx.datastore.preferences.protobuf.f fVar) {
        if (d(context)) {
            g(context, textPaint, b(context));
            return;
        }
        a();
        g(context, textPaint, this.f6719n);
        c(context, new e(this, context, textPaint, fVar));
    }

    public final void g(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull Typeface typeface) {
        boolean z10;
        float f10;
        Typeface a10 = g.a(context.getResources().getConfiguration(), typeface);
        if (a10 != null) {
            typeface = a10;
        }
        textPaint.setTypeface(typeface);
        int i10 = (~typeface.getStyle()) & this.f6709c;
        if ((i10 & 1) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        textPaint.setFakeBoldText(z10);
        if ((i10 & 2) != 0) {
            f10 = -0.25f;
        } else {
            f10 = 0.0f;
        }
        textPaint.setTextSkewX(f10);
        textPaint.setTextSize(this.f6716k);
        if (this.h) {
            textPaint.setLetterSpacing(this.f6714i);
        }
    }
}
