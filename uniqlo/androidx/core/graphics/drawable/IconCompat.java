package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f3030k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a, reason: collision with root package name */
    public int f3031a;

    /* renamed from: b, reason: collision with root package name */
    public Object f3032b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f3033c;

    /* renamed from: d, reason: collision with root package name */
    public Parcelable f3034d;

    /* renamed from: e, reason: collision with root package name */
    public int f3035e;

    /* renamed from: f, reason: collision with root package name */
    public int f3036f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f3037g;
    public PorterDuff.Mode h;

    /* renamed from: i, reason: collision with root package name */
    public String f3038i;

    /* renamed from: j, reason: collision with root package name */
    public String f3039j;

    /* loaded from: classes.dex */
    public static class a {
        public static Uri a(@NonNull Object obj) {
            return c.d(obj);
        }

        public static Drawable b(Icon icon, Context context) {
            return icon.loadDrawable(context);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static Icon c(IconCompat iconCompat, Context context) {
            Icon createWithBitmap;
            InputStream openInputStream;
            switch (iconCompat.f3031a) {
                case -1:
                    return (Icon) iconCompat.f3032b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    createWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f3032b);
                    break;
                case 2:
                    createWithBitmap = Icon.createWithResource(iconCompat.c(), iconCompat.f3035e);
                    break;
                case 3:
                    createWithBitmap = Icon.createWithData((byte[]) iconCompat.f3032b, iconCompat.f3035e, iconCompat.f3036f);
                    break;
                case 4:
                    createWithBitmap = Icon.createWithContentUri((String) iconCompat.f3032b);
                    break;
                case 5:
                    createWithBitmap = b.b((Bitmap) iconCompat.f3032b);
                    break;
                case 6:
                    if (Build.VERSION.SDK_INT >= 30) {
                        createWithBitmap = d.a(iconCompat.d());
                        break;
                    } else if (context != null) {
                        Uri d5 = iconCompat.d();
                        String scheme = d5.getScheme();
                        if (!"content".equals(scheme) && !"file".equals(scheme)) {
                            try {
                                openInputStream = new FileInputStream(new File((String) iconCompat.f3032b));
                            } catch (FileNotFoundException e10) {
                                Log.w("IconCompat", "Unable to load image from path: " + d5, e10);
                                openInputStream = null;
                                if (openInputStream != null) {
                                }
                            }
                        } else {
                            try {
                                openInputStream = context.getContentResolver().openInputStream(d5);
                            } catch (Exception e11) {
                                Log.w("IconCompat", "Unable to load image from URI: " + d5, e11);
                                openInputStream = null;
                                if (openInputStream != null) {
                                }
                            }
                        }
                        if (openInputStream != null) {
                            createWithBitmap = b.b(BitmapFactory.decodeStream(openInputStream));
                            break;
                        } else {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.d());
                        }
                    } else {
                        throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.d());
                    }
                    break;
            }
            ColorStateList colorStateList = iconCompat.f3037g;
            if (colorStateList != null) {
                createWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.h;
            if (mode != IconCompat.f3030k) {
                createWithBitmap.setTintMode(mode);
            }
            return createWithBitmap;
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public static Drawable a(Drawable drawable, Drawable drawable2) {
            return new AdaptiveIconDrawable(drawable, drawable2);
        }

        public static Icon b(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        public static int a(Object obj) {
            return ((Icon) obj).getResId();
        }

        public static String b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        public static int c(Object obj) {
            return ((Icon) obj).getType();
        }

        public static Uri d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    /* loaded from: classes.dex */
    public static class d {
        public static Icon a(Uri uri) {
            Icon createWithAdaptiveBitmapContentUri;
            createWithAdaptiveBitmapContentUri = Icon.createWithAdaptiveBitmapContentUri(uri);
            return createWithAdaptiveBitmapContentUri;
        }
    }

    public IconCompat() {
        this.f3031a = -1;
        this.f3033c = null;
        this.f3034d = null;
        this.f3035e = 0;
        this.f3036f = 0;
        this.f3037g = null;
        this.h = f3030k;
        this.f3038i = null;
    }

    @NonNull
    public static IconCompat a(Resources resources, @NonNull String str, int i10) {
        str.getClass();
        if (i10 != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.f3035e = i10;
            if (resources != null) {
                try {
                    iconCompat.f3032b = resources.getResourceName(i10);
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            } else {
                iconCompat.f3032b = str;
            }
            iconCompat.f3039j = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    public final int b() {
        int i10 = this.f3031a;
        if (i10 == -1) {
            return c.a(this.f3032b);
        }
        if (i10 == 2) {
            return this.f3035e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    @NonNull
    public final String c() {
        int i10 = this.f3031a;
        if (i10 == -1) {
            return c.b(this.f3032b);
        }
        if (i10 == 2) {
            String str = this.f3039j;
            if (str != null && !TextUtils.isEmpty(str)) {
                return this.f3039j;
            }
            return ((String) this.f3032b).split(":", -1)[0];
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    @NonNull
    public final Uri d() {
        int i10 = this.f3031a;
        if (i10 == -1) {
            return a.a(this.f3032b);
        }
        if (i10 != 4 && i10 != 6) {
            throw new IllegalStateException("called getUri() on " + this);
        }
        return Uri.parse((String) this.f3032b);
    }

    @NonNull
    public final String toString() {
        String str;
        if (this.f3031a == -1) {
            return String.valueOf(this.f3032b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        switch (this.f3031a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb2.append(str);
        switch (this.f3031a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f3032b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f3032b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f3039j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(b())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f3035e);
                if (this.f3036f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f3036f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f3032b);
                break;
        }
        if (this.f3037g != null) {
            sb2.append(" tint=");
            sb2.append(this.f3037g);
        }
        if (this.h != f3030k) {
            sb2.append(" mode=");
            sb2.append(this.h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public IconCompat(int i10) {
        this.f3033c = null;
        this.f3034d = null;
        this.f3035e = 0;
        this.f3036f = 0;
        this.f3037g = null;
        this.h = f3030k;
        this.f3038i = null;
        this.f3031a = i10;
    }
}
