package g1;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import g1.a;
import java.util.Comparator;
import w0.f;

/* compiled from: FocusStrategy.java */
/* loaded from: classes.dex */
public final class b {

    /* compiled from: FocusStrategy.java */
    /* loaded from: classes.dex */
    public interface a<T> {
    }

    /* compiled from: FocusStrategy.java */
    /* renamed from: g1.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0192b<T> implements Comparator<T> {

        /* renamed from: a, reason: collision with root package name */
        public final Rect f14521a = new Rect();

        /* renamed from: b, reason: collision with root package name */
        public final Rect f14522b = new Rect();

        /* renamed from: c, reason: collision with root package name */
        public final boolean f14523c;

        /* renamed from: d, reason: collision with root package name */
        public final a<T> f14524d;

        public C0192b(boolean z10, a.C0191a c0191a) {
            this.f14523c = z10;
            this.f14524d = c0191a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t7, T t10) {
            a.C0191a c0191a = (a.C0191a) this.f14524d;
            c0191a.getClass();
            Rect rect = this.f14521a;
            ((f) t7).e(rect);
            c0191a.getClass();
            Rect rect2 = this.f14522b;
            ((f) t10).e(rect2);
            int i10 = rect.top;
            int i11 = rect2.top;
            if (i10 < i11) {
                return -1;
            }
            if (i10 > i11) {
                return 1;
            }
            int i12 = rect.left;
            int i13 = rect2.left;
            boolean z10 = this.f14523c;
            if (i12 < i13) {
                if (!z10) {
                    return -1;
                }
                return 1;
            }
            if (i12 > i13) {
                if (z10) {
                    return -1;
                }
                return 1;
            }
            int i14 = rect.bottom;
            int i15 = rect2.bottom;
            if (i14 < i15) {
                return -1;
            }
            if (i14 > i15) {
                return 1;
            }
            int i16 = rect.right;
            int i17 = rect2.right;
            if (i16 < i17) {
                if (!z10) {
                    return -1;
                }
                return 1;
            }
            if (i16 > i17) {
                if (z10) {
                    return -1;
                }
                return 1;
            }
            return 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        if (r10.bottom <= r12.top) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0045, code lost:
    
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0043, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0033, code lost:
    
        if (r10.right <= r12.left) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x003a, code lost:
    
        if (r10.top >= r12.bottom) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0041, code lost:
    
        if (r10.left >= r12.right) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(int i10, @NonNull Rect rect, @NonNull Rect rect2, @NonNull Rect rect3) {
        boolean z10;
        int i11;
        int i12;
        boolean b9 = b(i10, rect, rect2);
        if (b(i10, rect, rect3) || !b9) {
            return false;
        }
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
        }
        if (!z10 || i10 == 17 || i10 == 66) {
            return true;
        }
        int d5 = d(i10, rect, rect2);
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 == 130) {
                        i11 = rect3.bottom;
                        i12 = rect.bottom;
                    } else {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                } else {
                    i11 = rect3.right;
                    i12 = rect.right;
                }
            } else {
                i11 = rect.top;
                i12 = rect3.top;
            }
        } else {
            i11 = rect.left;
            i12 = rect3.left;
        }
        if (d5 >= Math.max(1, i11 - i12)) {
            return false;
        }
        return true;
    }

    public static boolean b(int i10, @NonNull Rect rect, @NonNull Rect rect2) {
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            if (rect2.right >= rect.left && rect2.left <= rect.right) {
                return true;
            }
            return false;
        }
        if (rect2.bottom >= rect.top && rect2.top <= rect.bottom) {
            return true;
        }
        return false;
    }

    public static boolean c(int i10, @NonNull Rect rect, @NonNull Rect rect2) {
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 == 130) {
                        int i11 = rect.top;
                        int i12 = rect2.top;
                        if ((i11 < i12 || rect.bottom <= i12) && rect.bottom < rect2.bottom) {
                            return true;
                        }
                        return false;
                    }
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                int i13 = rect.left;
                int i14 = rect2.left;
                if ((i13 < i14 || rect.right <= i14) && rect.right < rect2.right) {
                    return true;
                }
                return false;
            }
            int i15 = rect.bottom;
            int i16 = rect2.bottom;
            if ((i15 > i16 || rect.top >= i16) && rect.top > rect2.top) {
                return true;
            }
            return false;
        }
        int i17 = rect.right;
        int i18 = rect2.right;
        if ((i17 > i18 || rect.left >= i18) && rect.left > rect2.left) {
            return true;
        }
        return false;
    }

    public static int d(int i10, @NonNull Rect rect, @NonNull Rect rect2) {
        int i11;
        int i12;
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 == 130) {
                        i11 = rect2.top;
                        i12 = rect.bottom;
                    } else {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                } else {
                    i11 = rect2.left;
                    i12 = rect.right;
                }
            } else {
                i11 = rect.top;
                i12 = rect2.bottom;
            }
        } else {
            i11 = rect.left;
            i12 = rect2.right;
        }
        return Math.max(0, i11 - i12);
    }

    public static int e(int i10, @NonNull Rect rect, @NonNull Rect rect2) {
        if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }
}
