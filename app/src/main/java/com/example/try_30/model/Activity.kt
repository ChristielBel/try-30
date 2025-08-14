package com.example.try_30.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.try_30.R

data class Activity(
    @StringRes val title: Int,
    @StringRes val description: Int,
    val difficulty: Difficulty,
    @DrawableRes val icon: Int,
    var isCompleted: Boolean = false
)

object ActivityRepository {
    val activities = listOf(
        Activity(
            R.string.drawing_title,
            R.string.drawing_description,
            Difficulty.MEDIUM,
            R.drawable.sincerely_media_s3tpywnslso_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.yoga_title,
            R.string.yoga_description,
            Difficulty.EASY,
            R.drawable.kike_vega_f2qh3yjz6jk_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.meditation_title,
            R.string.meditation_description,
            Difficulty.EASY,
            R.drawable.jared_rice_ntybbu66_si_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.calligraphy_title,
            R.string.calligraphy_description,
            Difficulty.MEDIUM,
            R.drawable.samir_bouaked_egeuzznpjve_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.pilates_title,
            R.string.pilates_description,
            Difficulty.MEDIUM,
            R.drawable.jaspinder_singh_vpve1xk1er4_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.running_title,
            R.string.running_description,
            Difficulty.EASY,
            R.drawable.shengpengpeng_cai_cpptead54nk_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.dance_title,
            R.string.dance_description,
            Difficulty.MEDIUM,
            R.drawable.ardian_lumi_6woj_wozqma_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.cooking_title,
            R.string.cooking_description,
            Difficulty.EASY,
            R.drawable.odiseo_castrejon_bg5rhvrh0jm_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.music_title,
            R.string.music_description,
            Difficulty.HARD,
            R.drawable.caleb_george_ph88thg_1yw_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.gardening_title,
            R.string.gardening_description,
            Difficulty.EASY,
            R.drawable.crystal_jo_pkctua_crao_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.scrapbooking_title,
            R.string.scrapbooking_description,
            Difficulty.MEDIUM,
            R.drawable.kristyna_squared_one_o66hjp0fcas_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.handicraft_title,
            R.string.handicraft_description,
            Difficulty.MEDIUM,
            R.drawable.margarida_afonso_ahmcpxdujv0_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.photography_title,
            R.string.photography_description,
            Difficulty.MEDIUM,
            R.drawable.thom_holmes_vvzr8rbeguk_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.swimming_title,
            R.string.swimming_description,
            Difficulty.MEDIUM,
            R.drawable.todd_quackenbush_e9pjo_vl3e8_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.boardgames_title,
            R.string.boardgames_description,
            Difficulty.EASY,
            R.drawable.madeline_liu_4rfz_d2echa_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.podcast_title,
            R.string.podcast_description,
            Difficulty.EASY,
            R.drawable.jonathan_velasquez_c1zn57gfdb0_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.mandala_title,
            R.string.mandala_description,
            Difficulty.EASY,
            R.drawable.jayshree_sharma__lmnlj5vvdq_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.tennis_title,
            R.string.tennis_description,
            Difficulty.HARD,
            R.drawable.j_schiemann_z4sxy1_3wdy_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.hiking_title,
            R.string.hiking_description,
            Difficulty.MEDIUM,
            R.drawable.toomas_tartes_yizrl9n_eda_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.origami_title,
            R.string.origami_description,
            Difficulty.MEDIUM,
            R.drawable.richard_kasperowski_9ryv_bzqjdq_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.astrology_title,
            R.string.astrology_description,
            Difficulty.EASY,
            R.drawable.nastya_dulhiier_dfrlrylhcoq_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.pottery_title,
            R.string.pottery_description,
            Difficulty.HARD,
            R.drawable.jessica_ruscello_g8vpq_xvxxy_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.journaling_title,
            R.string.journaling_description,
            Difficulty.EASY,
            R.drawable.sixteen_miles_out_3zvhsfizyme_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.sign_language_title,
            R.string.sign_language_description,
            Difficulty.HARD,
            R.drawable.samantha_gades_nquchxpxeuy_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.macrame_title,
            R.string.macrame_description,
            Difficulty.MEDIUM,
            R.drawable.susan_wilkinson_lf04vufcgmk_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.floristry_title,
            R.string.floristry_description,
            Difficulty.MEDIUM,
            R.drawable.joanna_kosinska_21yl9xcp5h4_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.soapmaking_title,
            R.string.soapmaking_description,
            Difficulty.MEDIUM,
            R.drawable.heather_ford_fbrds0jy_hw_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.badminton_title,
            R.string.badminton_description,
            Difficulty.MEDIUM,
            R.drawable.allison_saeng_vrqmhmymq1c_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.speedreading_title,
            R.string.speedreading_description,
            Difficulty.HARD,
            R.drawable.blaz_photo_zmrlzh40kms_unsplash,
            isCompleted = false
        ),
        Activity(
            R.string.singing_title,
            R.string.singing_description,
            Difficulty.MEDIUM,
            R.drawable.steven_erixon_izwvpt7gggu_unsplash,
            isCompleted = false
        )
    )
}