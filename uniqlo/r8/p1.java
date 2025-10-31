package r8;

import com.fastretailing.data.cms.entity.CmsDataType;
import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.HomeStylingListResult;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductStylesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class p1<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CmsDataType f29366a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f29367b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29368c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f29369d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f29370e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z1<Object, Object, Object> f29371f;

    /* compiled from: ProductStylesDataManagerImpl.kt */
    /* loaded from: classes.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29372a;

        static {
            int[] iArr = new int[CmsDataType.values().length];
            try {
                iArr[CmsDataType.STYLE_IDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CmsDataType.PRODUCT_IDS_PLUS_COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CmsDataType.HASH_TAG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f29372a = iArr;
        }
    }

    public p1(CmsDataType cmsDataType, boolean z10, String str, String str2, String str3, z1<Object, Object, Object> z1Var) {
        this.f29366a = cmsDataType;
        this.f29367b = z10;
        this.f29368c = str;
        this.f29369d = str2;
        this.f29370e = str3;
        this.f29371f = z1Var;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        String str;
        SPAResponseT it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HomeStylingListResult homeStylingListResult = (HomeStylingListResult) it.getResult();
        if (homeStylingListResult != null) {
            int i10 = a.f29372a[this.f29366a.ordinal()];
            boolean z10 = this.f29367b;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        str = "HASH_TAG:" + z10 + ':' + this.f29370e;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    str = "PRODUCT_IDS_PLUS_COLOR:" + z10 + ':' + this.f29369d;
                }
            } else {
                str = "STYLE_IDS:" + z10 + ':' + this.f29368c;
            }
            z1<Object, Object, Object> z1Var = this.f29371f;
            z1Var.f29492l.c(new Pair<>(str, z1Var.f29485d.a(homeStylingListResult)));
        }
    }
}
