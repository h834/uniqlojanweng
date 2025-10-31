package y4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import java.util.HashMap;
import y4.w;

/* compiled from: Visibility.java */
/* loaded from: classes.dex */
public abstract class m0 extends w {
    public static final String[] I = {"android:visibility:visibility", "android:visibility:parent"};
    public int H = 3;

    /* compiled from: Visibility.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public boolean f36598a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f36599b;

        /* renamed from: c, reason: collision with root package name */
        public int f36600c;

        /* renamed from: d, reason: collision with root package name */
        public int f36601d;

        /* renamed from: e, reason: collision with root package name */
        public ViewGroup f36602e;

        /* renamed from: f, reason: collision with root package name */
        public ViewGroup f36603f;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b M(c0 c0Var, c0 c0Var2) {
        b bVar = new b();
        bVar.f36598a = false;
        bVar.f36599b = false;
        if (c0Var != null) {
            HashMap hashMap = c0Var.f36534a;
            if (hashMap.containsKey("android:visibility:visibility")) {
                bVar.f36600c = ((Integer) hashMap.get("android:visibility:visibility")).intValue();
                bVar.f36602e = (ViewGroup) hashMap.get("android:visibility:parent");
                if (c0Var2 != null) {
                    HashMap hashMap2 = c0Var2.f36534a;
                    if (hashMap2.containsKey("android:visibility:visibility")) {
                        bVar.f36601d = ((Integer) hashMap2.get("android:visibility:visibility")).intValue();
                        bVar.f36603f = (ViewGroup) hashMap2.get("android:visibility:parent");
                        if (c0Var == null && c0Var2 != null) {
                            int i10 = bVar.f36600c;
                            int i11 = bVar.f36601d;
                            if (i10 == i11 && bVar.f36602e == bVar.f36603f) {
                                return bVar;
                            }
                            if (i10 != i11) {
                                if (i10 == 0) {
                                    bVar.f36599b = false;
                                    bVar.f36598a = true;
                                } else if (i11 == 0) {
                                    bVar.f36599b = true;
                                    bVar.f36598a = true;
                                }
                            } else if (bVar.f36603f == null) {
                                bVar.f36599b = false;
                                bVar.f36598a = true;
                            } else if (bVar.f36602e == null) {
                                bVar.f36599b = true;
                                bVar.f36598a = true;
                            }
                        } else if (c0Var != null && bVar.f36601d == 0) {
                            bVar.f36599b = true;
                            bVar.f36598a = true;
                        } else if (c0Var2 == null && bVar.f36600c == 0) {
                            bVar.f36599b = false;
                            bVar.f36598a = true;
                        }
                        return bVar;
                    }
                }
                bVar.f36601d = -1;
                bVar.f36603f = null;
                if (c0Var == null) {
                }
                if (c0Var != null) {
                }
                if (c0Var2 == null) {
                    bVar.f36599b = false;
                    bVar.f36598a = true;
                }
                return bVar;
            }
        }
        bVar.f36600c = -1;
        bVar.f36602e = null;
        if (c0Var2 != null) {
        }
        bVar.f36601d = -1;
        bVar.f36603f = null;
        if (c0Var == null) {
        }
        if (c0Var != null) {
        }
        if (c0Var2 == null) {
        }
        return bVar;
    }

    public final void L(c0 c0Var) {
        View view = c0Var.f36535b;
        int visibility = view.getVisibility();
        HashMap hashMap = c0Var.f36534a;
        hashMap.put("android:visibility:visibility", Integer.valueOf(visibility));
        hashMap.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        hashMap.put("android:visibility:screenLocation", iArr);
    }

    @Override // y4.w
    public final void e(@NonNull c0 c0Var) {
        L(c0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (M(q(r3, false), t(r3, false)).f36598a != false) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c5  */
    @Override // y4.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Animator m(@NonNull ViewGroup viewGroup, c0 c0Var, c0 c0Var2) {
        View view;
        boolean z10;
        View view2;
        int i10;
        Object obj;
        c0 c0Var3;
        float f10;
        int i11;
        ViewGroup viewGroup2;
        Bitmap bitmap;
        float f11;
        float f12;
        float f13;
        Float f14;
        b M = M(c0Var, c0Var2);
        if (M.f36598a && (M.f36602e != null || M.f36603f != null)) {
            boolean z11 = true;
            float f15 = 0.0f;
            if (M.f36599b) {
                if ((this.H & 1) == 1 && c0Var2 != null) {
                    View view3 = c0Var2.f36535b;
                    if (c0Var == null) {
                        View view4 = (View) view3.getParent();
                    }
                    h hVar = (h) this;
                    if (c0Var != null && (f14 = (Float) c0Var.f36534a.get("android:fade:transitionAlpha")) != null) {
                        f13 = f14.floatValue();
                    } else {
                        f13 = 0.0f;
                    }
                    if (f13 != 1.0f) {
                        f15 = f13;
                    }
                    return hVar.N(view3, f15, 1.0f);
                }
                return null;
            }
            int i12 = M.f36601d;
            if ((this.H & 2) == 2 && c0Var != null) {
                if (c0Var2 != null) {
                    view = c0Var2.f36535b;
                } else {
                    view = null;
                }
                View view5 = c0Var.f36535b;
                View view6 = (View) view5.getTag(R.id.save_overlay_view);
                if (view6 != null) {
                    c0Var3 = c0Var;
                    i10 = i12;
                    obj = "android:fade:transitionAlpha";
                    f10 = 1.0f;
                    view = null;
                } else {
                    if (view != null && view.getParent() != null) {
                        if (i12 == 4 || view5 == view) {
                            view6 = null;
                            z10 = false;
                        }
                        z10 = true;
                        view = null;
                        view6 = null;
                    } else {
                        if (view != null) {
                            view6 = view;
                            view = null;
                            z10 = false;
                        }
                        z10 = true;
                        view = null;
                        view6 = null;
                    }
                    if (z10) {
                        if (view5.getParent() == null) {
                            c0Var3 = c0Var;
                            i10 = i12;
                            view6 = view5;
                            obj = "android:fade:transitionAlpha";
                            f10 = 1.0f;
                            z11 = false;
                        } else if (view5.getParent() instanceof View) {
                            View view7 = (View) view5.getParent();
                            if (!M(t(view7, true), q(view7, true)).f36598a) {
                                Matrix matrix = new Matrix();
                                matrix.setTranslate(-view7.getScrollX(), -view7.getScrollY());
                                j0 j0Var = f0.f36566a;
                                j0Var.f(view5, matrix);
                                j0Var.g(viewGroup, matrix);
                                RectF rectF = new RectF(0.0f, 0.0f, view5.getWidth(), view5.getHeight());
                                matrix.mapRect(rectF);
                                int round = Math.round(rectF.left);
                                int round2 = Math.round(rectF.top);
                                int round3 = Math.round(rectF.right);
                                int round4 = Math.round(rectF.bottom);
                                ImageView imageView = new ImageView(view5.getContext());
                                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                boolean z12 = !view5.isAttachedToWindow();
                                boolean isAttachedToWindow = viewGroup.isAttachedToWindow();
                                if (z12) {
                                    if (!isAttachedToWindow) {
                                        view2 = view;
                                        i10 = i12;
                                        obj = "android:fade:transitionAlpha";
                                        bitmap = null;
                                        if (bitmap != null) {
                                            imageView.setImageBitmap(bitmap);
                                        }
                                        imageView.measure(View.MeasureSpec.makeMeasureSpec(round3 - round, 1073741824), View.MeasureSpec.makeMeasureSpec(round4 - round2, 1073741824));
                                        imageView.layout(round, round2, round3, round4);
                                        view6 = imageView;
                                    } else {
                                        viewGroup2 = (ViewGroup) view5.getParent();
                                        int indexOfChild = viewGroup2.indexOfChild(view5);
                                        view2 = view;
                                        viewGroup.getOverlay().add(view5);
                                        i11 = indexOfChild;
                                    }
                                } else {
                                    view2 = view;
                                    i11 = 0;
                                    viewGroup2 = null;
                                }
                                i10 = i12;
                                int round5 = Math.round(rectF.width());
                                obj = "android:fade:transitionAlpha";
                                int round6 = Math.round(rectF.height());
                                if (round5 > 0 && round6 > 0) {
                                    float min = Math.min(1.0f, 1048576.0f / (round5 * round6));
                                    int round7 = Math.round(round5 * min);
                                    int round8 = Math.round(round6 * min);
                                    matrix.postTranslate(-rectF.left, -rectF.top);
                                    matrix.postScale(min, min);
                                    Picture picture = new Picture();
                                    Canvas beginRecording = picture.beginRecording(round7, round8);
                                    beginRecording.concat(matrix);
                                    view5.draw(beginRecording);
                                    picture.endRecording();
                                    bitmap = Bitmap.createBitmap(picture);
                                } else {
                                    bitmap = null;
                                }
                                if (z12) {
                                    viewGroup.getOverlay().remove(view5);
                                    viewGroup2.addView(view5, i11);
                                }
                                if (bitmap != null) {
                                }
                                imageView.measure(View.MeasureSpec.makeMeasureSpec(round3 - round, 1073741824), View.MeasureSpec.makeMeasureSpec(round4 - round2, 1073741824));
                                imageView.layout(round, round2, round3, round4);
                                view6 = imageView;
                            } else {
                                view2 = view;
                                i10 = i12;
                                obj = "android:fade:transitionAlpha";
                                int id2 = view7.getId();
                                if (view7.getParent() == null && id2 != -1) {
                                    viewGroup.findViewById(id2);
                                }
                            }
                            c0Var3 = c0Var;
                            view = view2;
                            f10 = 1.0f;
                            z11 = false;
                        }
                    }
                    view2 = view;
                    i10 = i12;
                    obj = "android:fade:transitionAlpha";
                    c0Var3 = c0Var;
                    view = view2;
                    f10 = 1.0f;
                    z11 = false;
                }
                HashMap hashMap = c0Var3.f36534a;
                if (view6 != null) {
                    if (!z11) {
                        int[] iArr = (int[]) hashMap.get("android:visibility:screenLocation");
                        int i13 = iArr[0];
                        int i14 = iArr[1];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr2);
                        view6.offsetLeftAndRight((i13 - iArr2[0]) - view6.getLeft());
                        view6.offsetTopAndBottom((i14 - iArr2[1]) - view6.getTop());
                        viewGroup.getOverlay().add(view6);
                    }
                    h hVar2 = (h) this;
                    f0.f36566a.getClass();
                    Float f16 = (Float) hashMap.get(obj);
                    if (f16 != null) {
                        f12 = f16.floatValue();
                    } else {
                        f12 = f10;
                    }
                    ObjectAnimator N = hVar2.N(view6, f12, 0.0f);
                    if (!z11) {
                        if (N == null) {
                            viewGroup.getOverlay().remove(view6);
                            return N;
                        }
                        view5.setTag(R.id.save_overlay_view, view6);
                        b(new l0(this, viewGroup, view6, view5));
                        return N;
                    }
                    return N;
                }
                Object obj2 = obj;
                if (view != null) {
                    int visibility = view.getVisibility();
                    f0.c(view, 0);
                    h hVar3 = (h) this;
                    f0.f36566a.getClass();
                    Float f17 = (Float) hashMap.get(obj2);
                    if (f17 != null) {
                        f11 = f17.floatValue();
                    } else {
                        f11 = f10;
                    }
                    ObjectAnimator N2 = hVar3.N(view, f11, 0.0f);
                    if (N2 != null) {
                        a aVar = new a(i10, view);
                        N2.addListener(aVar);
                        N2.addPauseListener(aVar);
                        b(aVar);
                        return N2;
                    }
                    f0.c(view, visibility);
                    return N2;
                }
            }
            return null;
        }
        return null;
    }

    @Override // y4.w
    public final String[] s() {
        return I;
    }

    @Override // y4.w
    public final boolean u(c0 c0Var, c0 c0Var2) {
        if (c0Var == null && c0Var2 == null) {
            return false;
        }
        if (c0Var != null && c0Var2 != null && c0Var2.f36534a.containsKey("android:visibility:visibility") != c0Var.f36534a.containsKey("android:visibility:visibility")) {
            return false;
        }
        b M = M(c0Var, c0Var2);
        if (!M.f36598a) {
            return false;
        }
        if (M.f36600c != 0 && M.f36601d != 0) {
            return false;
        }
        return true;
    }

    /* compiled from: Visibility.java */
    /* loaded from: classes.dex */
    public static class a extends AnimatorListenerAdapter implements w.d {

        /* renamed from: a, reason: collision with root package name */
        public final View f36592a;

        /* renamed from: b, reason: collision with root package name */
        public final int f36593b;

        /* renamed from: c, reason: collision with root package name */
        public final ViewGroup f36594c;

        /* renamed from: e, reason: collision with root package name */
        public boolean f36596e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f36597f = false;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f36595d = true;

        public a(int i10, View view) {
            this.f36592a = view;
            this.f36593b = i10;
            this.f36594c = (ViewGroup) view.getParent();
            f(true);
        }

        @Override // y4.w.d
        public final void a() {
            f(false);
        }

        @Override // y4.w.d
        public final void c(@NonNull w wVar) {
            if (!this.f36597f) {
                f0.c(this.f36592a, this.f36593b);
                ViewGroup viewGroup = this.f36594c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            f(false);
            wVar.y(this);
        }

        @Override // y4.w.d
        public final void e() {
            f(true);
        }

        public final void f(boolean z10) {
            ViewGroup viewGroup;
            if (this.f36595d && this.f36596e != z10 && (viewGroup = this.f36594c) != null) {
                this.f36596e = z10;
                e0.a(viewGroup, z10);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f36597f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (!this.f36597f) {
                f0.c(this.f36592a, this.f36593b);
                ViewGroup viewGroup = this.f36594c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            f(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationPause(Animator animator) {
            if (!this.f36597f) {
                f0.c(this.f36592a, this.f36593b);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationResume(Animator animator) {
            if (!this.f36597f) {
                f0.c(this.f36592a, 0);
            }
        }

        @Override // y4.w.d
        public final void b() {
        }

        @Override // y4.w.d
        public final void d(@NonNull w wVar) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }
}
