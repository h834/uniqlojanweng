package androidx.media3.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.media3.ui.SubtitleView;
import d2.k;
import d2.y;
import f4.r;
import f4.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: CanvasSubtitleOutput.java */
/* loaded from: classes.dex */
public final class a extends View implements SubtitleView.a {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f5298a;

    /* renamed from: b, reason: collision with root package name */
    public List<c2.a> f5299b;

    /* renamed from: c, reason: collision with root package name */
    public int f5300c;

    /* renamed from: d, reason: collision with root package name */
    public float f5301d;

    /* renamed from: e, reason: collision with root package name */
    public f4.a f5302e;

    /* renamed from: f, reason: collision with root package name */
    public float f5303f;

    public a(Context context) {
        super(context, null);
        this.f5298a = new ArrayList();
        this.f5299b = Collections.emptyList();
        this.f5300c = 0;
        this.f5301d = 0.0533f;
        this.f5302e = f4.a.f13492g;
        this.f5303f = 0.08f;
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public final void a(List<c2.a> list, f4.a aVar, float f10, int i10, float f11) {
        this.f5299b = list;
        this.f5302e = aVar;
        this.f5301d = f10;
        this.f5300c = i10;
        this.f5303f = f11;
        while (true) {
            ArrayList arrayList = this.f5298a;
            if (arrayList.size() < list.size()) {
                arrayList.add(new r(getContext()));
            } else {
                invalidate();
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:0x043b, code lost:
    
        if (r6 < r3) goto L186;
     */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04ee  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        List<c2.a> list;
        int i10;
        int i11;
        int i12;
        int i13;
        float f10;
        int i14;
        int i15;
        boolean z10;
        int i16;
        boolean z11;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z12;
        boolean z13;
        int round;
        float f11;
        int i21;
        float f12;
        Canvas canvas2;
        boolean z14;
        SpannableStringBuilder spannableStringBuilder;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        Canvas canvas3;
        float f13;
        int i29;
        int i30;
        List<c2.a> list2 = this.f5299b;
        if (list2.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom > paddingTop && width > paddingLeft) {
            int i31 = paddingBottom - paddingTop;
            float b9 = s.b(this.f5301d, this.f5300c, height, i31);
            if (b9 <= 0.0f) {
                return;
            }
            int size = list2.size();
            int i32 = 0;
            while (i32 < size) {
                c2.a aVar = list2.get(i32);
                if (aVar.f7041x != Integer.MIN_VALUE) {
                    CharSequence charSequence = aVar.f7027a;
                    Bitmap bitmap = aVar.f7030d;
                    Layout.Alignment alignment = aVar.f7029c;
                    list = list2;
                    int i33 = aVar.f7039v;
                    i14 = size;
                    float f14 = aVar.f7040w;
                    float f15 = aVar.f7036r;
                    i13 = paddingBottom;
                    float f16 = aVar.f7037s;
                    i12 = width;
                    boolean z15 = aVar.f7038t;
                    i11 = paddingTop;
                    int i34 = aVar.u;
                    i10 = paddingLeft;
                    int i35 = aVar.f7041x;
                    f10 = b9;
                    float f17 = aVar.f7042y;
                    i15 = i32;
                    int i36 = aVar.f7032f;
                    float f18 = aVar.f7031e;
                    if (i36 == 0) {
                        f13 = 1.0f - f18;
                        i29 = 0;
                    } else {
                        f13 = (-f18) - 1.0f;
                        i29 = 1;
                    }
                    int i37 = aVar.f7033i;
                    if (i37 != 0) {
                        if (i37 != 2) {
                            i30 = i37;
                        } else {
                            i30 = 0;
                        }
                    } else {
                        i30 = 2;
                    }
                    aVar = new c2.a(charSequence, null, alignment, bitmap, f13, i29, i30, -3.4028235E38f, Integer.MIN_VALUE, i33, f14, f15, f16, z15, i34, i35, f17);
                } else {
                    list = list2;
                    i10 = paddingLeft;
                    i11 = paddingTop;
                    i12 = width;
                    i13 = paddingBottom;
                    f10 = b9;
                    i14 = size;
                    i15 = i32;
                }
                float b10 = s.b(aVar.f7040w, aVar.f7039v, height, i31);
                int i38 = i15;
                r rVar = (r) this.f5298a.get(i38);
                f4.a aVar2 = this.f5302e;
                float f19 = this.f5303f;
                rVar.getClass();
                Bitmap bitmap2 = aVar.f7030d;
                if (bitmap2 == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                CharSequence charSequence2 = aVar.f7027a;
                if (z10) {
                    if (TextUtils.isEmpty(charSequence2)) {
                        canvas3 = canvas;
                        i17 = height;
                        i18 = i31;
                        i19 = i38;
                        canvas2 = canvas3;
                        i32 = i19 + 1;
                        height = i17;
                        i31 = i18;
                        list2 = list;
                        size = i14;
                        paddingBottom = i13;
                        width = i12;
                        paddingTop = i11;
                        paddingLeft = i10;
                        b9 = f10;
                    } else if (aVar.f7038t) {
                        i16 = aVar.u;
                    } else {
                        i16 = aVar2.f13495c;
                    }
                } else {
                    i16 = -16777216;
                }
                CharSequence charSequence3 = rVar.f13572i;
                if (charSequence3 != charSequence2 && (charSequence3 == null || !charSequence3.equals(charSequence2))) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                TextPaint textPaint = rVar.f13570f;
                float f20 = aVar.f7037s;
                float f21 = aVar.f7036r;
                i17 = height;
                int i39 = aVar.f7035q;
                i18 = i31;
                float f22 = aVar.f7034p;
                i19 = i38;
                int i40 = aVar.f7033i;
                int i41 = aVar.f7032f;
                boolean z16 = z10;
                float f23 = aVar.f7031e;
                Layout.Alignment alignment2 = aVar.f7028b;
                if (z11 && y.a(rVar.f13573j, alignment2) && rVar.f13574k == bitmap2 && rVar.f13575l == f23 && rVar.f13576m == i41) {
                    i20 = i41;
                    if (y.a(Integer.valueOf(rVar.f13577n), Integer.valueOf(i40)) && rVar.f13578o == f22 && y.a(Integer.valueOf(rVar.f13579p), Integer.valueOf(i39)) && rVar.f13580q == f21 && rVar.f13581r == f20 && rVar.f13582s == aVar2.f13493a && rVar.f13583t == aVar2.f13494b && rVar.u == i16 && rVar.f13585w == aVar2.f13496d && rVar.f13584v == aVar2.f13497e && y.a(textPaint.getTypeface(), aVar2.f13498f) && rVar.f13586x == f10 && rVar.f13587y == b10 && rVar.f13588z == f19) {
                        int i42 = i10;
                        if (rVar.A == i42) {
                            i10 = i42;
                            int i43 = i11;
                            if (rVar.B == i43) {
                                i11 = i43;
                                int i44 = i12;
                                if (rVar.C == i44) {
                                    i12 = i44;
                                    int i45 = i13;
                                    if (rVar.D == i45) {
                                        canvas3 = canvas;
                                        i13 = i45;
                                        rVar.a(canvas3, z16);
                                        canvas2 = canvas3;
                                        i32 = i19 + 1;
                                        height = i17;
                                        i31 = i18;
                                        list2 = list;
                                        size = i14;
                                        paddingBottom = i13;
                                        width = i12;
                                        paddingTop = i11;
                                        paddingLeft = i10;
                                        b9 = f10;
                                    } else {
                                        i13 = i45;
                                    }
                                } else {
                                    i12 = i44;
                                }
                            } else {
                                i11 = i43;
                            }
                        } else {
                            i10 = i42;
                        }
                    }
                    z12 = z16;
                } else {
                    i20 = i41;
                    z12 = z16;
                }
                rVar.f13572i = charSequence2;
                rVar.f13573j = alignment2;
                rVar.f13574k = bitmap2;
                rVar.f13575l = f23;
                rVar.f13576m = i20;
                rVar.f13577n = i40;
                rVar.f13578o = f22;
                rVar.f13579p = i39;
                rVar.f13580q = f21;
                rVar.f13581r = f20;
                rVar.f13582s = aVar2.f13493a;
                rVar.f13583t = aVar2.f13494b;
                rVar.u = i16;
                rVar.f13585w = aVar2.f13496d;
                rVar.f13584v = aVar2.f13497e;
                textPaint.setTypeface(aVar2.f13498f);
                float f24 = f10;
                rVar.f13586x = f24;
                rVar.f13587y = b10;
                rVar.f13588z = f19;
                int i46 = i10;
                rVar.A = i46;
                int i47 = i11;
                rVar.B = i47;
                int i48 = i12;
                rVar.C = i48;
                int i49 = i13;
                rVar.D = i49;
                if (z12) {
                    rVar.f13572i.getClass();
                    CharSequence charSequence4 = rVar.f13572i;
                    if (charSequence4 instanceof SpannableStringBuilder) {
                        spannableStringBuilder = (SpannableStringBuilder) charSequence4;
                    } else {
                        spannableStringBuilder = new SpannableStringBuilder(rVar.f13572i);
                    }
                    int i50 = rVar.C - rVar.A;
                    int i51 = rVar.D - rVar.B;
                    textPaint.setTextSize(rVar.f13586x);
                    int i52 = (int) ((rVar.f13586x * 0.125f) + 0.5f);
                    int i53 = i52 * 2;
                    int i54 = i50 - i53;
                    float f25 = rVar.f13580q;
                    if (f25 != -3.4028235E38f) {
                        i54 = (int) (i54 * f25);
                    }
                    if (i54 <= 0) {
                        k.f("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
                        i10 = i46;
                        f10 = f24;
                        i11 = i47;
                        i13 = i49;
                        i12 = i48;
                        z14 = z12;
                        canvas2 = canvas;
                    } else {
                        i10 = i46;
                        if (rVar.f13587y > 0.0f) {
                            f10 = f24;
                            i11 = i47;
                            i22 = 0;
                            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) rVar.f13587y), 0, spannableStringBuilder.length(), 16711680);
                        } else {
                            f10 = f24;
                            i11 = i47;
                            i22 = 0;
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                        if (rVar.f13585w == 1) {
                            ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(i22, spannableStringBuilder2.length(), ForegroundColorSpan.class);
                            int i55 = 0;
                            for (int length = foregroundColorSpanArr.length; i55 < length; length = length) {
                                spannableStringBuilder2.removeSpan(foregroundColorSpanArr[i55]);
                                i55++;
                            }
                        }
                        if (Color.alpha(rVar.f13583t) > 0) {
                            int i56 = rVar.f13585w;
                            if (i56 != 0 && i56 != 2) {
                                i13 = i49;
                                spannableStringBuilder2.setSpan(new BackgroundColorSpan(rVar.f13583t), 0, spannableStringBuilder2.length(), 16711680);
                            } else {
                                i13 = i49;
                                spannableStringBuilder.setSpan(new BackgroundColorSpan(rVar.f13583t), 0, spannableStringBuilder.length(), 16711680);
                            }
                        } else {
                            i13 = i49;
                        }
                        Layout.Alignment alignment3 = rVar.f13573j;
                        if (alignment3 == null) {
                            alignment3 = Layout.Alignment.ALIGN_CENTER;
                        }
                        i12 = i48;
                        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, textPaint, i54, alignment3, rVar.f13568d, rVar.f13569e, true);
                        rVar.E = staticLayout;
                        int height2 = staticLayout.getHeight();
                        int lineCount = rVar.E.getLineCount();
                        int i57 = 0;
                        int i58 = 0;
                        while (i57 < lineCount) {
                            i58 = Math.max((int) Math.ceil(rVar.E.getLineWidth(i57)), i58);
                            i57++;
                            lineCount = lineCount;
                            z12 = z12;
                            i52 = i52;
                        }
                        int i59 = i52;
                        z13 = z12;
                        if (rVar.f13580q == -3.4028235E38f || i58 >= i54) {
                            i54 = i58;
                        }
                        int i60 = i54 + i53;
                        float f26 = rVar.f13578o;
                        if (f26 != -3.4028235E38f) {
                            int round2 = Math.round(i50 * f26);
                            int i61 = rVar.A;
                            int i62 = round2 + i61;
                            int i63 = rVar.f13579p;
                            if (i63 != 1) {
                                if (i63 == 2) {
                                    i62 -= i60;
                                }
                            } else {
                                i62 = ((i62 * 2) - i60) / 2;
                            }
                            i23 = Math.max(i62, i61);
                            i24 = Math.min(i60 + i23, rVar.C);
                        } else {
                            i23 = rVar.A + ((i50 - i60) / 2);
                            i24 = i23 + i60;
                        }
                        int i64 = i24 - i23;
                        if (i64 <= 0) {
                            k.f("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
                            canvas2 = canvas;
                            z14 = z13;
                        } else {
                            float f27 = rVar.f13575l;
                            if (f27 != -3.4028235E38f) {
                                if (rVar.f13576m == 0) {
                                    i25 = Math.round(i51 * f27) + rVar.B;
                                    int i65 = rVar.f13577n;
                                    if (i65 != 2) {
                                        if (i65 == 1) {
                                            i25 = ((i25 * 2) - height2) / 2;
                                        }
                                        i27 = i25 + height2;
                                        i28 = rVar.D;
                                        if (i27 <= i28) {
                                        }
                                    } else {
                                        i25 -= height2;
                                        i27 = i25 + height2;
                                        i28 = rVar.D;
                                        if (i27 <= i28) {
                                            i25 = i28 - height2;
                                        } else {
                                            i26 = rVar.B;
                                        }
                                    }
                                } else {
                                    int lineBottom = rVar.E.getLineBottom(0) - rVar.E.getLineTop(0);
                                    float f28 = rVar.f13575l;
                                    if (f28 >= 0.0f) {
                                        i25 = Math.round(f28 * lineBottom) + rVar.B;
                                        i27 = i25 + height2;
                                        i28 = rVar.D;
                                        if (i27 <= i28) {
                                        }
                                    } else {
                                        i25 = Math.round((f28 + 1.0f) * lineBottom) + rVar.D;
                                        i25 -= height2;
                                        i27 = i25 + height2;
                                        i28 = rVar.D;
                                        if (i27 <= i28) {
                                        }
                                    }
                                }
                            } else {
                                i25 = (rVar.D - height2) - ((int) (i51 * rVar.f13588z));
                            }
                            i26 = i25;
                            Layout.Alignment alignment4 = alignment3;
                            rVar.E = new StaticLayout(spannableStringBuilder, textPaint, i64, alignment4, rVar.f13568d, rVar.f13569e, true);
                            rVar.F = new StaticLayout(spannableStringBuilder2, textPaint, i64, alignment4, rVar.f13568d, rVar.f13569e, true);
                            rVar.G = i23;
                            rVar.H = i26;
                            rVar.I = i59;
                        }
                    }
                    rVar.a(canvas2, z14);
                    i32 = i19 + 1;
                    height = i17;
                    i31 = i18;
                    list2 = list;
                    size = i14;
                    paddingBottom = i13;
                    width = i12;
                    paddingTop = i11;
                    paddingLeft = i10;
                    b9 = f10;
                } else {
                    i10 = i46;
                    f10 = f24;
                    i11 = i47;
                    i13 = i49;
                    i12 = i48;
                    z13 = z12;
                    rVar.f13574k.getClass();
                    Bitmap bitmap3 = rVar.f13574k;
                    int i66 = rVar.C;
                    int i67 = rVar.A;
                    int i68 = rVar.D;
                    int i69 = rVar.B;
                    float f29 = i66 - i67;
                    float f30 = (rVar.f13578o * f29) + i67;
                    float f31 = i68 - i69;
                    float f32 = (rVar.f13575l * f31) + i69;
                    int round3 = Math.round(f29 * rVar.f13580q);
                    float f33 = rVar.f13581r;
                    if (f33 != -3.4028235E38f) {
                        round = Math.round(f31 * f33);
                    } else {
                        round = Math.round((bitmap3.getHeight() / bitmap3.getWidth()) * round3);
                    }
                    int i70 = rVar.f13579p;
                    if (i70 == 2) {
                        f11 = round3;
                    } else {
                        if (i70 == 1) {
                            f11 = round3 / 2;
                        }
                        int round4 = Math.round(f30);
                        i21 = rVar.f13577n;
                        if (i21 != 2) {
                            f12 = round;
                        } else {
                            if (i21 == 1) {
                                f12 = round / 2;
                            }
                            int round5 = Math.round(f32);
                            rVar.J = new Rect(round4, round5, round3 + round4, round + round5);
                        }
                        f32 -= f12;
                        int round52 = Math.round(f32);
                        rVar.J = new Rect(round4, round52, round3 + round4, round + round52);
                    }
                    f30 -= f11;
                    int round42 = Math.round(f30);
                    i21 = rVar.f13577n;
                    if (i21 != 2) {
                    }
                    f32 -= f12;
                    int round522 = Math.round(f32);
                    rVar.J = new Rect(round42, round522, round3 + round42, round + round522);
                }
                canvas2 = canvas;
                z14 = z13;
                rVar.a(canvas2, z14);
                i32 = i19 + 1;
                height = i17;
                i31 = i18;
                list2 = list;
                size = i14;
                paddingBottom = i13;
                width = i12;
                paddingTop = i11;
                paddingLeft = i10;
                b9 = f10;
            }
        }
    }
}
