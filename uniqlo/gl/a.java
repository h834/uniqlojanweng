package gl;

import com.fastretailing.data.cms.entity.CmsImageSpa;
import com.fastretailing.data.cms.entity.CmsMembershipBanner;
import com.fastretailing.data.cms.entity.CmsMembershipBannerContent;
import com.fastretailing.data.cms.entity.CmsMembershipBannerSpa;
import hl.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.z;

/* compiled from: MemberBannerMapper.kt */
/* loaded from: classes2.dex */
public final class a implements x<hl.a, CmsMembershipBannerSpa> {
    @NotNull
    public static hl.a d(@NotNull CmsMembershipBannerSpa entity) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        List<CmsMembershipBannerContent> body;
        CmsMembershipBannerContent cmsMembershipBannerContent;
        List<CmsImageSpa> children;
        CmsImageSpa cmsImageSpa;
        List<CmsMembershipBannerContent> body2;
        CmsMembershipBannerContent cmsMembershipBannerContent2;
        List<CmsMembershipBannerContent> body3;
        CmsMembershipBannerContent cmsMembershipBannerContent3;
        List<CmsImageSpa> children2;
        CmsImageSpa cmsImageSpa2;
        List<CmsMembershipBannerContent> body4;
        CmsMembershipBannerContent cmsMembershipBannerContent4;
        List<CmsMembershipBannerContent> body5;
        CmsMembershipBannerContent cmsMembershipBannerContent5;
        List<CmsImageSpa> children3;
        CmsImageSpa cmsImageSpa3;
        List<CmsMembershipBannerContent> body6;
        CmsMembershipBannerContent cmsMembershipBannerContent6;
        Intrinsics.checkNotNullParameter(entity, "entity");
        hl.a aVar = new hl.a(new LinkedHashMap());
        CmsMembershipBanner unlinked = entity.getUnlinked();
        String str6 = null;
        if (unlinked != null && (body6 = unlinked.getBody()) != null && (cmsMembershipBannerContent6 = (CmsMembershipBannerContent) z.v(body6)) != null) {
            str = cmsMembershipBannerContent6.getUrl();
        } else {
            str = null;
        }
        if (unlinked != null && (body5 = unlinked.getBody()) != null && (cmsMembershipBannerContent5 = (CmsMembershipBannerContent) z.v(body5)) != null && (children3 = cmsMembershipBannerContent5.getChildren()) != null && (cmsImageSpa3 = (CmsImageSpa) z.v(children3)) != null) {
            str2 = cmsImageSpa3.getSmallMediumImageUrl();
        } else {
            str2 = null;
        }
        a.C0213a c0213a = new a.C0213a(str, str2);
        Map<String, a.C0213a> map = aVar.f15962a;
        map.put("unlinked", c0213a);
        CmsMembershipBanner registered = entity.getRegistered();
        if (registered != null && (body4 = registered.getBody()) != null && (cmsMembershipBannerContent4 = (CmsMembershipBannerContent) z.v(body4)) != null) {
            str3 = cmsMembershipBannerContent4.getUrl();
        } else {
            str3 = null;
        }
        if (registered != null && (body3 = registered.getBody()) != null && (cmsMembershipBannerContent3 = (CmsMembershipBannerContent) z.v(body3)) != null && (children2 = cmsMembershipBannerContent3.getChildren()) != null && (cmsImageSpa2 = (CmsImageSpa) z.v(children2)) != null) {
            str4 = cmsImageSpa2.getSmallMediumImageUrl();
        } else {
            str4 = null;
        }
        map.put("registered", new a.C0213a(str3, str4));
        CmsMembershipBanner unregistered = entity.getUnregistered();
        if (unregistered != null && (body2 = unregistered.getBody()) != null && (cmsMembershipBannerContent2 = (CmsMembershipBannerContent) z.v(body2)) != null) {
            str5 = cmsMembershipBannerContent2.getUrl();
        } else {
            str5 = null;
        }
        if (unregistered != null && (body = unregistered.getBody()) != null && (cmsMembershipBannerContent = (CmsMembershipBannerContent) z.v(body)) != null && (children = cmsMembershipBannerContent.getChildren()) != null && (cmsImageSpa = (CmsImageSpa) z.v(children)) != null) {
            str6 = cmsImageSpa.getSmallMediumImageUrl();
        }
        map.put("unregistered", new a.C0213a(str5, str6));
        return aVar;
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ hl.a a(CmsMembershipBannerSpa cmsMembershipBannerSpa) {
        return d(cmsMembershipBannerSpa);
    }

    @Override // w7.x
    @NotNull
    public final List<hl.a> b(@NotNull List<? extends CmsMembershipBannerSpa> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends CmsMembershipBannerSpa> list = entities;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d((CmsMembershipBannerSpa) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        CmsMembershipBannerSpa entity = (CmsMembershipBannerSpa) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return zr.o.b(d(entity));
    }
}
