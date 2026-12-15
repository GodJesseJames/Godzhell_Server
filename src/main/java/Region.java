import lombok.Getter;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.*;
import java.util.zip.*;


public class Region {

    public static final int FULL_NPC_TILE_FLAG = 0x100000;
    private static final File CUSTOM_REGION_FILE = new File("./Data/world/custom_regions.txt");
    private static volatile int[][] configuredRegionCopies = new int[0][];
    /**
     * A map containing each region as the key, and a Collection of real world
     * objects as the value.
     */
    private static HashMap<Integer, ArrayList<WorldObject2>> worldObjects = new HashMap<>();

    private static final WorldObject2[] EXISTANT_OBJECTS = {
            new WorldObject2(75,2610,3265,0,0,0),
            new WorldObject2(4123,3078,3491,0,10,0),
            new WorldObject2(4128,3045,3750,0,10,0),
            new WorldObject2(848,3079,3497,0,10,-2),
            new WorldObject2(7409,3044,3749,0,10,0),
            new WorldObject2(7409,3045,3749,0,10,0),
            new WorldObject2(7409,3046,3749,0,10,0),
            new WorldObject2(7409,3047,3749,0,10,0),
            new WorldObject2(7409,3048,3749,0,10,0),
            new WorldObject2(7409,3048,3748,0,10,0),
            new WorldObject2(7409,3048,3747,0,10,0),
            new WorldObject2(7409,3048,3746,0,10,0),
            new WorldObject2(7409,3048,3745,0,10,0),
            new WorldObject2(7409,3048,3744,0,10,0),
            new WorldObject2(7409,3048,3743,0,10,0),
            new WorldObject2(7409,3048,3742,0,10,0),
            new WorldObject2(7409,3048,3741,0,10,0),
            new WorldObject2(7409,3047,3741,0,10,0),
            new WorldObject2(7409,3046,3741,0,10,0),
            new WorldObject2(7409,3045,3741,0,10,0),
            new WorldObject2(7409,3044,3741,0,10,0),
            new WorldObject2(7409,3044,3742,0,10,0),
            new WorldObject2(7409,3044,3743,0,10,0),
            new WorldObject2(7409,3044,3744,0,10,0),
            new WorldObject2(7409,3044,3745,0,10,0),
            new WorldObject2(7409,3044,3746,0,10,0),
            new WorldObject2(7409,3044,3747,0,10,0),
            new WorldObject2(7409,3044,3748,0,10,0),
            new WorldObject2(7409,3044,3750,0,10,0),
            new WorldObject2(7409,3044,3751,0,10,0),
            new WorldObject2(7409,3046,3750,0,10,0),
            new WorldObject2(7409,3046,3751,0,10,0),
            new WorldObject2(7409,3046,3752,0,10,0),
            new WorldObject2(7409,3045,3752,0,10,0),
            new WorldObject2(7409,3044,3752,0,10,0),
            new WorldObject2(7288,3036,3652,0,10,-4),
            new WorldObject2(2783,3306,3204,0,10,0),
            new WorldObject2(2565,3356,3416,0,10,-3),
            new WorldObject2(362,2768,2756,0,10,-3),
            new WorldObject2(3496,3565,3095,0,10,0),
            new WorldObject2(2472,3303,3123,0,10,0),
            new WorldObject2(2213,2901,3557,0,10,0),
            new WorldObject2(7319,3098,3505,0,10,0),
            new WorldObject2(2213,3116,9846,0,10,0),
            new WorldObject2(2213,2605,3157,0,10,-1),
            new WorldObject2(1276,2976,3402,0,10,-1),
            new WorldObject2(1308,2982,3398,0,10,-1),
            new WorldObject2(1307,2982,3403,0,10,-1),
            new WorldObject2(1309,2978,3404,0,10,-1),
            new WorldObject2(1306,2979,3402,0,10,-1),
            new WorldObject2(61,3114,9836,0,10,0),
            new WorldObject2(2513,3121,9838,0,10,0),
            new WorldObject2(76,3469,9488,0,10,-3),
            new WorldObject2(4483,3054,3437,0,10,0),
            new WorldObject2(767,3096,3468,0,10,0),
            new WorldObject2(2213,3426,3536,0,10,-1),
            new WorldObject2(2213,3088,3520,0,10,0),
            new WorldObject2(2213,3084,3520,0,10,0),
            new WorldObject2(2213,2896,3531,0,10,0),
            new WorldObject2(2213,2895,3531,0,10,0),
            new WorldObject2(2213,2894,3531,0,10,0),
            new WorldObject2(2213,2893,3531,0,10,0),
            new WorldObject2(2213,2892,3531,0,10,0),
            new WorldObject2(2213,2891,3531,0,10,0),
            new WorldObject2(2213,2890,3531,0,10,0),
            new WorldObject2(4408,3377,9820,0,10,-1),
            new WorldObject2(2465,3101,3843,0,10,-1),
            new WorldObject2(2468,2732,3474,0,10,-1),
            new WorldObject2(2467,3105,3927,0,10,-1),
            new WorldObject2(4126,3102,3928,0,10,0),
            new WorldObject2(2783,3228,3438,0,10,-3),
            new WorldObject2(2213,3303,3651,0,10,0),
            new WorldObject2(2213,2964,3394,0,10,0),
            new WorldObject2(2213,2965,3394,0,10,0),
            new WorldObject2(2213,2966,3394,0,10,0),
            new WorldObject2(2213,2967,3394,0,10,0),
            new WorldObject2(4876,2969,3384,0,10,0),
            new WorldObject2(4878,2969,3381,0,10,0),
            new WorldObject2(4877,2961,3383,0,10,0),
            new WorldObject2(2562,2961,3380,0,10,1),
            new WorldObject2(2560,2965,3376,0,10,0),
            new WorldObject2(76,2959,3381,0,10,-1),
            new WorldObject2(3323,2964,3008,0,10,0),
            new WorldObject2(3323,2964,3007,0,10,0),
            new WorldObject2(3323,2964,3006,0,10,0),
            new WorldObject2(3323,2964,3005,0,10,0),
            new WorldObject2(2213,2965,3353,0,10,0),
            new WorldObject2(2213,2964,3353,0,10,0),
            new WorldObject2(2213,3034,3404,0,10,0),
            new WorldObject2(2213,3241,3520,0,10,-1),
            new WorldObject2(2213,2348,3171,0,10,-1),
            new WorldObject2(2213,2348,3172,0,10,-1),
            new WorldObject2(299,2335,3179,0,10,0),
            new WorldObject2(2416,2340,3168,0,10,-1),
            new WorldObject2(75,2330,3171,0,10,-3),
            new WorldObject2(1306,2343,3169,0,10,-1),
            new WorldObject2(1306,2343,3174,0,10,-1),
            new WorldObject2(61,2340,3179,0,10,0),
            new WorldObject2(409,3093,3506,0,10,0),
            new WorldObject2(1308,3302,3485,0,10,-1),
            new WorldObject2(1308,3301,3485,0,10,-1),
            new WorldObject2(1308,3300,3485,0,10,-1),
            new WorldObject2(1307,2299,3483,0,10,-1),
            new WorldObject2(1307,3295,3482,0,10,-1),
            new WorldObject2(1309,3301,3487,0,10,-1),
            new WorldObject2(1306,3298,3484,0,10,-1),
            new WorldObject2(8151,2605,4773,0,10,-1),
            new WorldObject2(8151,2603,4773,0,10,-1),
            new WorldObject2(2213,3564,3289,0,10,0),
            new WorldObject2(3323,2536,4717,0,10,0),
            new WorldObject2(2213,2536,4716,0,10,0),
            new WorldObject2(2213,2849,1944,0,10,0),
            new WorldObject2(2478,2836,1950,0,10,0),
            new WorldObject2(2480,2843,1952,0,10,0),
            new WorldObject2(2481,2848,1952,0,10,0),
            new WorldObject2(2482,2853,1953,0,10,0),
            new WorldObject2(2483,2856,1953,0,10,0),
            new WorldObject2(2484,2859,1935,0,10,0),
            new WorldObject2(2487,2848,1934,0,10,0),
            new WorldObject2(2486,2843,1934,0,10,0),
            new WorldObject2(2485,2836,1934,0,10,0),
            new WorldObject2(2479,2837,1945,0,10,0),
            new WorldObject2(2488,2857,1945,0,10,0),
            new WorldObject2(2489,2858,1942,0,10,0),
            new WorldObject2(2490,2838,1941,0,10,0),
            new WorldObject2(2213,3387,3231,0,10,-1),
            new WorldObject2(2213,3387,3233,0,10,-1),
            new WorldObject2(2213,3365,3231,0,10,-1),
            new WorldObject2(2213,3365,3233,0,10,-1),
            new WorldObject2(362,3383,3226,0,10,-1),
            new WorldObject2(362,3383,3227,0,10,-1),
            new WorldObject2(362,3383,3228,0,10,-1),
            new WorldObject2(362,3383,3229,0,10,-1),
            new WorldObject2(362,3383,3230,0,10,-1),
            new WorldObject2(362,3383,3231,0,10,-1),
            new WorldObject2(362,3383,3233,0,10,-1),
            new WorldObject2(362,3383,3234,0,10,-1),
            new WorldObject2(362,3383,3235,0,10,-1),
            new WorldObject2(362,3383,3236,0,10,-1),
            new WorldObject2(362,3383,3237,0,10,-1),
            new WorldObject2(362,3383,3238,0,10,-1),
            new WorldObject2(362,3369,3226,0,10,-1),
            new WorldObject2(362,3369,3227,0,10,-1),
            new WorldObject2(362,3369,3228,0,10,-1),
            new WorldObject2(362,3369,3229,0,10,-1),
            new WorldObject2(362,3369,3230,0,10,-1),
            new WorldObject2(362,3369,3231,0,10,-1),
            new WorldObject2(362,3369,3233,0,10,-1),
            new WorldObject2(362,3369,3234,0,10,-1),
            new WorldObject2(362,3369,3235,0,10,-1),
            new WorldObject2(362,3369,3236,0,10,-1),
            new WorldObject2(362,3369,3237,0,10,-1),
            new WorldObject2(362,3369,3238,0,10,-1),
            new WorldObject2(1815,1824,4840,0,10,-1),
            new WorldObject2(450,3042,9763,0,10,-1),
            new WorldObject2(2107,3047,9765,0,10,-1),
            new WorldObject2(11666,3051,9772,0,10,-1),
            new WorldObject2(362,3364,3007,0,10,-3),
            new WorldObject2(362,3363,3007,0,10,-3),
            new WorldObject2(362,3362,3007,0,10,-3),
            new WorldObject2(362,3361,3007,0,10,-3),
            new WorldObject2(362,3360,3007,0,10,-3),
            new WorldObject2(362,3359,3007,0,10,-3),
            new WorldObject2(362,3358,3007,0,10,-3),
            new WorldObject2(362,3357,3007,0,10,-3),
            new WorldObject2(362,3356,3007,0,10,-3),
            new WorldObject2(362,3355,3007,0,10,-3),
            new WorldObject2(362,3354,3007,0,10,-3),
            new WorldObject2(362,3353,3007,0,10,-3),
            new WorldObject2(362,3352,3007,0,10,-3),
            new WorldObject2(362,3351,3007,0,10,-3),
            new WorldObject2(362,3350,3007,0,10,-3),
            new WorldObject2(362,3349,3007,0,10,-3),
            new WorldObject2(362,3347,3007,0,10,-3),
            new WorldObject2(362,3347,3006,0,10,-3),
            new WorldObject2(362,3347,3005,0,10,-3),
            new WorldObject2(362,3347,3004,0,10,-3),
            new WorldObject2(362,3347,3003,0,10,-3),
            new WorldObject2(362,3347,3002,0,10,-3),
            new WorldObject2(362,3347,3001,0,10,-3),
            new WorldObject2(362,3347,3000,0,10,-3),
            new WorldObject2(362,3347,2999,0,10,-3),
            new WorldObject2(362,3354,2939,0,10,-3),
            new WorldObject2(362,3353,2939,0,10,-3),
            new WorldObject2(362,3352,2939,0,10,-3),
            new WorldObject2(362,3351,2939,0,10,-3),
            new WorldObject2(362,3350,2939,0,10,-3),
            new WorldObject2(362,3349,2939,0,10,-3),
            new WorldObject2(2213,3365,2971,0,10,-1),
            new WorldObject2(2213,3365,2970,0,10,-1),
            new WorldObject2(2213,3365,2968,0,10,-1),
            new WorldObject2(2213,3365,2973,0,10,-1),
            new WorldObject2(2213,3365,2969,0,10,-1),
            new WorldObject2(4149,3093,3482,0,10,-1),
            new WorldObject2(4149,3096,3482,0,10,-1),
            new WorldObject2(4149,3091,3482,0,10,-1),
            new WorldObject2(3192,3087,3486,0,10,-1),
            new WorldObject2(2213,3279,3501,0,10,0),
            new WorldObject2(2213,3277,3518,0,10,0),
            new WorldObject2(2213,3272,3518,0,10,0),
            new WorldObject2(362,3272,3519,0,10,0),
            new WorldObject2(362,3272,3520,0,10,0),
            new WorldObject2(362,3276,3519,0,10,0),
            new WorldObject2(362,3276,3520,0,10,0),
            new WorldObject2(4150,2468,3179,0,10,0),
            new WorldObject2(4151,2469,3179,0,10,0),
            new WorldObject2(4152,2894,3538,0,10,0),
            new WorldObject2(4153,2893,3538,0,10,0),
            new WorldObject2(4154,2892,3538,0,10,0),
            new WorldObject2(4155,2470,3177,0,10,0),
            new WorldObject2(4156,2471,3177,0,10,0),
            new WorldObject2(4157,2889,3538,0,10,0),
            new WorldObject2(2465,2888,3538,0,10,0),
            new WorldObject2(2474,2471,3179,0,10,0),
            new WorldObject2(6836,3080,3506,0,10,0),
            new WorldObject2(6425,3215,2957,0,10,0),
            new WorldObject2(6425,3217,2955,0,10,0),
            new WorldObject2(6425,3215,2952,0,10,0),
            new WorldObject2(6425,3212,2952,0,10,0),
            new WorldObject2(6425,3211,2955,0,10,0),
            new WorldObject2(6425,3212,2957,0,10,0),
            new WorldObject2(2213,3543,3436,0,10,0),
            new WorldObject2(2213,3846,3678,0,10,0),
            new WorldObject2(2213,2546,3422,0,10,0),
            new WorldObject2(2213,3205,9380,0,10,0),
            new WorldObject2(4387,2582,4518,0,10,-1),
            new WorldObject2(4388,2587,4518,0,10,-1),
            new WorldObject2(362,3093,3933,0,10,-3),
            new WorldObject2(362,3093,3934,0,10,-3),
            new WorldObject2(2213,3257,3290,0,10,1),
            new WorldObject2(2213,3257,3291,0,10,1),
            new WorldObject2(2213,3257,3288,0,10,1),
            new WorldObject2(2213,3257,3287,0,10,1),
            new WorldObject2(2783,3252,3291,0,10,0),
            new WorldObject2(2783,3252,3289,0,10,0),
            new WorldObject2(2728,3256,3292,0,10,0),
            new WorldObject2(2728,3254,3292,0,10,0),
            new WorldObject2(2380,3256,3285,0,10,-1),
            new WorldObject2(2213,3114,9850,0,10,0),
            new WorldObject2(2213,3115,9850,0,10,0),
            new WorldObject2(2213,3116,9850,0,10,0),
            new WorldObject2(2213,3117,9850,0,10,0),
            new WorldObject2(2213,3118,9850,0,10,0),
            new WorldObject2(2213,3119,9850,0,10,0),
            new WorldObject2(2213,3120,9850,0,10,0),
            new WorldObject2(2213,3121,9850,0,10,0),
            new WorldObject2(2213,3116,9846,0,10,0),
            new WorldObject2(2213,2459,3178,0,10,0),
            new WorldObject2(2213,2460,3178,0,10,0),
            new WorldObject2(2213,2461,3178,0,10,0),
            new WorldObject2(2213,2462,3178,0,10,0),
            new WorldObject2(6552,2467,3177,0,10,0),
            new WorldObject2(11666,2465,3172,0,10,-1),
            new WorldObject2(1306,2474,3192,0,10,-1),
            new WorldObject2(2106,2465,3185,0,10,-1),
            new WorldObject2(2098,2465,3184,0,10,-1),
            new WorldObject2(2091,2464,3183,0,10,-1),
            new WorldObject2(2096,2463,3183,0,10,-1),
            new WorldObject2(2093,2462,3184,0,10,-1),
            new WorldObject2(2094,2462,3185,0,10,-1),
            new WorldObject2(2102,2463,3186,0,10,-1),
            new WorldObject2(2213,2385,3485,0,10,1),
            new WorldObject2(2213,2385,3486,0,10,1),
            new WorldObject2(2213,2385,3487,0,10,1),
            new WorldObject2(2213,2385,3488,0,10,1),
            new WorldObject2(2213,2385,3489,0,10,1),
            new WorldObject2(2213,2385,3490,0,10,1),
            new WorldObject2(2213,2385,3491,0,10,1),
            new WorldObject2(7409,2389,3489,0,10,0),
            new WorldObject2(7409,2389,3490,0,10,0),
            new WorldObject2(7409,2389,3491,0,10,0),
            new WorldObject2(7409,2389,3492,0,10,0),
            new WorldObject2(7409,2389,3493,0,10,0),
            new WorldObject2(7409,2389,3494,0,10,0),
            new WorldObject2(7409,2389,3495,0,10,0),
            new WorldObject2(7409,2389,3486,0,10,0),
            new WorldObject2(7409,2389,3485,0,10,0),
            new WorldObject2(7409,2389,3484,0,10,0),
            new WorldObject2(7409,2389,3483,0,10,0),
            new WorldObject2(7409,2389,3482,0,10,0),
            new WorldObject2(7409,2389,3481,0,10,0),
            new WorldObject2(2466,2386,3492,0,10,0),
            new WorldObject2(2213,3022,3454,0,10,1),
            new WorldObject2(2213,3022,3453,0,10,1),
            new WorldObject2(2213,3022,3452,0,10,1),
            new WorldObject2(2213,3022,3451,0,10,1),
            new WorldObject2(2213,3022,3450,0,10,1),
            new WorldObject2(2213,3022,3449,0,10,1),
            new WorldObject2(1306,3016,3461,0,10,-1),
            new WorldObject2(884,2984,3466,0,10,1),
            new WorldObject2(404,3237,3209,0,10,-3),
            new WorldObject2(404,3236,3209,0,10,-3),
            new WorldObject2(404,3235,3209,0,10,-3),
            new WorldObject2(404,3234,3209,0,10,-3),
            new WorldObject2(4113,3206,3222,0,10,-3),
            new WorldObject2(5259,3237,3201,0,10,-2),
            new WorldObject2(2213,3222,3217,0,10,0),
            new WorldObject2(2213,3221,3217,0,10,0),
            new WorldObject2(2213,3222,3220,0,10,0),
            new WorldObject2(2213,3221,3220,0,10,0),
            new WorldObject2(2213,3094,3499,0,10,1),
            new WorldObject2(2213,3094,3498,0,10,1),
            new WorldObject2(2213,3094,3497,0,10,1),
            new WorldObject2(2213,3095,3496,0,10,0),
            new WorldObject2(2213,3096,3496,0,10,0),
            new WorldObject2(2213,3097,3496,0,10,1),
            new WorldObject2(2213,3097,3495,0,10,1),
            new WorldObject2(2213,3097,3494,0,10,1),
            new WorldObject2(2213,3097,3493,0,10,1),
            new WorldObject2(2213,3097,3492,0,10,1),
            new WorldObject2(2213,3097,3491,0,10,1),
            new WorldObject2(2213,3096,3491,0,10,0),
            new WorldObject2(2213,3095,3491,0,10,0),
            new WorldObject2(2213,3094,3490,0,10,1),
            new WorldObject2(2213,3094,3489,0,10,1),
            new WorldObject2(2213,3094,3488,0,10,1),
            new WorldObject2(564,3094,3493,0,10,1),
            new WorldObject2(563,3095,3493,0,10,-1),
            new WorldObject2(562,3094,3494,0,10,1),
            new WorldObject2(566,3095,3494,0,10,-1),
            new WorldObject2(10,3092,3492,0,10,1),
            new WorldObject2(4078,3094,3500,0,10,1),
            new WorldObject2(4078,3095,3500,0,10,1),
            new WorldObject2(4078,3096,3500,0,10,1),
            new WorldObject2(4078,3097,3500,0,10,1),
            new WorldObject2(4078,3098,3500,0,10,1),
            new WorldObject2(4089,3099,3500,0,10,1),
            new WorldObject2(4078,3099,3499,0,10,2),
            new WorldObject2(4078,3099,3498,0,10,2),
            new WorldObject2(4078,3099,3497,0,10,2),
            new WorldObject2(4078,3099,3496,0,10,2),
            new WorldObject2(4078,3099,3495,0,10,2),
            new WorldObject2(4078,3099,3494,0,10,2),
            new WorldObject2(4078,3099,3493,0,10,2),
            new WorldObject2(4078,3099,3492,0,10,2),
            new WorldObject2(4078,3099,3491,0,10,2),
            new WorldObject2(4078,3099,3490,0,10,2),
            new WorldObject2(4078,3099,3489,0,10,2),
            new WorldObject2(4078,3099,3488,0,10,2),
            new WorldObject2(4089,3099,3487,0,10,2),
            new WorldObject2(4078,3098,3487,0,10,-1),
            new WorldObject2(4078,3097,3487,0,10,-1),
            new WorldObject2(4078,3096,3487,0,10,-1),
            new WorldObject2(4078,3095,3487,0,10,-1),
            new WorldObject2(4078,3094,3487,0,10,-1),
            new WorldObject2(4078,3093,3487,0,10,-1),
            new WorldObject2(4078,3092,3487,0,10,-1),
            new WorldObject2(4078,3091,3487,0,10,-1),
            new WorldObject2(4089,3090,3487,0,10,-1),
            new WorldObject2(4078,3090,3488,0,10,0),
            new WorldObject2(4089,3090,3489,0,10,0),
            new WorldObject2(4089,3090,3492,0,10,-1),
            new WorldObject2(4078,3090,3493,0,10,0),
            new WorldObject2(4078,3090,3497,0,10,0),
            new WorldObject2(4078,3090,3498,0,10,0),
            new WorldObject2(4078,3090,3499,0,10,0),
            new WorldObject2(4089,3090,3500,0,10,0),
            new WorldObject2(4078,3091,3500,0,10,1),
            new WorldObject2(2213,2862,3756,0,10,0),
            new WorldObject2(2213,3270,3347,0,10,1),
            new WorldObject2(2213,3270,3348,0,10,1),
            new WorldObject2(2213,3270,3349,0,10,1),
            new WorldObject2(2213,3270,3350,0,10,1),
            new WorldObject2(2213,3270,3351,0,10,1),
            new WorldObject2(2783,3265,3346,0,10,2),
            new WorldObject2(2783,3263,3346,0,10,2),
            new WorldObject2(2213,3300,3306,0,10,0),
            new WorldObject2(2213,3301,3306,0,10,0),
            new WorldObject2(2213,3302,3306,0,10,0),
            new WorldObject2(2213,3303,3306,0,10,0),
            new WorldObject2(362,3306,3303,0,10,0),
            new WorldObject2(362,3305,3303,0,10,0),
            new WorldObject2(362,3304,3303,0,10,0),
            new WorldObject2(362,3303,3303,0,10,0),
            new WorldObject2(362,3300,3303,0,10,0),
            new WorldObject2(362,3299,3303,0,10,0),
            new WorldObject2(362,3298,3303,0,10,0),
            new WorldObject2(362,3297,3303,0,10,0),
            new WorldObject2(362,3296,3303,0,10,0),
            new WorldObject2(362,3295,3303,0,10,0),
            new WorldObject2(362,3301,3296,0,10,0),
            new WorldObject2(362,3302,3296,0,10,0),
            new WorldObject2(362,3296,3296,0,10,0),
            new WorldObject2(362,3295,3296,0,10,0),
            new WorldObject2(362,3294,3296,0,10,0),
            new WorldObject2(362,3293,3296,0,10,0),
            new WorldObject2(362,3298,3309,0,10,0),
            new WorldObject2(362,3301,3309,0,10,0),
            new WorldObject2(362,3302,3309,0,10,0),
            new WorldObject2(2213,3353, 3332,0,10,0),
            new WorldObject2(2213,3352, 3332,0,10,0),
            new WorldObject2(2213,3351, 3332,0,10,0),
            new WorldObject2(2213,3350, 3332,0,10,0),
    };
    private void addClip(int x, int y, int height, int shift) {
        int regionAbsX = (id >> 8) * 64;
        int regionAbsY = (id & 0xff) * 64;
        if (clips[height] == null) {
            clips[height] = new int[64][64];
        }
        clips[height][x - regionAbsX][y - regionAbsY] |= shift;
    }
 
    private int getClip(int x, int y, int height) {
        int regionAbsX = (id >> 8) * 64;
        int regionAbsY = (id & 0xff) * 64;
        if (clips[height] == null) {
            return 0;
        }
        return clips[height][x - regionAbsX][y - regionAbsY];
    }
    public static Region get(int regionId) {
        if (regionArray == null) {
            return null;
        }
        for (Region r : regionArray) {
            if (r.id == regionId) {
                return r;
            }
        }
        return null;
    }

    static synchronized boolean registerDynamicRegion(int regionId) {
        if (regionId < 0 || regionId > 0xffff) {
            throw new IllegalArgumentException("Region ID must be between 0 and 65535: " + regionId);
        }
        if (get(regionId) != null) {
            return false;
        }
        Region[] regions = regionArray == null ? new Region[0] : regionArray;
        regionArray = Arrays.copyOf(regions, regions.length + 1);
        regionArray[regions.length] = new Region(regionId, false);
        return true;
    }

    static synchronized void unregisterDynamicRegion(int regionId) {
        if (regionArray == null) {
            return;
        }
        Region[] remaining = Arrays.stream(regionArray)
                .filter(region -> region != null && region.id != regionId)
                .toArray(Region[]::new);
        regionArray = remaining;
        worldObjects.remove(regionId);
    }

    static void copyRegionContents(int sourceRegionId, int destinationRegionId) {
        Region source = get(sourceRegionId);
        Region destination = get(destinationRegionId);
        if (source == null || destination == null || source == destination) {
            return;
        }

        for (int plane = 0; plane < source.clips.length; plane++) {
            int[][] sourcePlane = source.clips[plane];
            if (sourcePlane == null) {
                destination.clips[plane] = null;
                continue;
            }
            destination.clips[plane] = new int[sourcePlane.length][];
            for (int x = 0; x < sourcePlane.length; x++) {
                destination.clips[plane][x] = sourcePlane[x] == null ? null : sourcePlane[x].clone();
            }
        }

        Collection<WorldObject2> sourceObjects = worldObjects.get(sourceRegionId);
        if (sourceObjects == null) {
            worldObjects.remove(destinationRegionId);
            return;
        }
        int offsetX = RegionHelper.getRegionBaseX(destinationRegionId)
                - RegionHelper.getRegionBaseX(sourceRegionId);
        int offsetY = RegionHelper.getRegionBaseY(destinationRegionId)
                - RegionHelper.getRegionBaseY(sourceRegionId);
        ArrayList<WorldObject2> copiedObjects = new ArrayList<>(sourceObjects.size());
        for (WorldObject2 object : sourceObjects) {
            if (object != null) {
                copiedObjects.add(new WorldObject2(object.getId(), object.getX() + offsetX,
                        object.getY() + offsetY, object.getHeight(), object.getType(), object.getFace()));
            }
        }
        worldObjects.put(destinationRegionId, copiedObjects);
    }

    /** Loads custom region IDs from the configured file, preserving their listed order. */
    public static void init() {
        List<String> lines = Collections.emptyList();
        if (CUSTOM_REGION_FILE.isFile()) {
            try {
                lines = Files.readAllLines(CUSTOM_REGION_FILE.toPath(), StandardCharsets.UTF_8);
            } catch (IOException e) {
                System.err.println("[Region] Unable to read custom regions from " + CUSTOM_REGION_FILE);
                e.printStackTrace();
            }
        }
        CustomRegionConfiguration configuration = parseCustomRegionConfiguration(lines);
        configuredRegionCopies = configuration.getRegionCopies();
        init(configuration.getRegionIds());
    }

    static CustomRegionConfiguration parseCustomRegionConfiguration(List<String> lines) {
        List<Integer> customRegionIds = new ArrayList<>();
        List<int[]> regionCopies = new ArrayList<>();
        for (int i = 0; i < lines.size(); i++) {
            String entry = lines.get(i).split("#", 2)[0].trim();
            if (entry.isEmpty()) {
                continue;
            }
            String[] ids = entry.split(",", -1);
            try {
                if (ids.length == 1) {
                    customRegionIds.add(parseRegionId(ids[0]));
                } else if (ids.length == 2) {
                    int sourceRegionId = parseRegionId(ids[0]);
                    int destinationRegionId = parseRegionId(ids[1]);
                    if (sourceRegionId == destinationRegionId) {
                        throw new NumberFormatException("source and destination must differ");
                    }
                    customRegionIds.add(sourceRegionId);
                    customRegionIds.add(destinationRegionId);
                    regionCopies.add(new int[] {sourceRegionId, destinationRegionId});
                } else {
                    throw new NumberFormatException("expected one ID or a source,destination pair");
                }
            } catch (NumberFormatException e) {
                System.err.println("[Region] Ignoring invalid custom region entry on line " + (i + 1) + ": " + entry);
            }
        }
        return new CustomRegionConfiguration(customRegionIds.stream().mapToInt(Integer::intValue).toArray(),
                regionCopies.toArray(new int[0][]));
    }

    private static int parseRegionId(String text) {
        int regionId = Integer.parseInt(text.trim());
        if (regionId < 0 || regionId > 0xffff) {
            throw new NumberFormatException("outside 0..65535");
        }
        return regionId;
    }

    static int[][] getConfiguredRegionCopies() {
        int[][] copies = configuredRegionCopies;
        int[][] copy = new int[copies.length][];
        for (int i = 0; i < copies.length; i++) {
            copy[i] = copies[i].clone();
        }
        return copy;
    }

    static final class CustomRegionConfiguration {
        private final int[] regionIds;
        private final int[][] regionCopies;

        private CustomRegionConfiguration(int[] regionIds, int[][] regionCopies) {
            this.regionIds = regionIds;
            this.regionCopies = regionCopies;
        }

        int[] getRegionIds() {
            return regionIds.clone();
        }

        int[][] getRegionCopies() {
            int[][] copies = new int[regionCopies.length][];
            for (int i = 0; i < regionCopies.length; i++) {
                copies[i] = regionCopies[i].clone();
            }
            return copies;
        }
    }

    /** Registers the requested regions first in the specified order, then retains all loaded regions. */
    public static void init(int... customRegionIds) {
        if (customRegionIds == null) {
            throw new IllegalArgumentException("Custom region IDs must not be null");
        }

        Map<Integer, Region> orderedRegions = new LinkedHashMap<>();
        for (int regionId : customRegionIds) {
            if (regionId < 0 || regionId > 0xffff) {
                throw new IllegalArgumentException("Region ID must be between 0 and 65535: " + regionId);
            }
            Region region = get(regionId);
            orderedRegions.putIfAbsent(regionId, region == null ? new Region(regionId, false) : region);
        }
        if (regionArray != null) {
            for (Region region : regionArray) {
                if (region != null) {
                    orderedRegions.putIfAbsent(region.id, region);
                }
            }
        }
        regionArray = orderedRegions.values().toArray(new Region[0]);
    }

    static int[] getLoadedRegionIds() {
        if (regionArray == null) {
            return new int[0];
        }
        return Arrays.stream(regionArray).filter(region -> region != null).mapToInt(region -> region.id).toArray();
    }

    public static int[] getRandomWalkableTile(Random random, int height) {
        if (random == null || regionArray == null || regionArray.length == 0) {
            return null;
        }
        int plane = Math.max(0, Math.min(3, height));
        for (int attempt = 0; attempt < 128; attempt++) {
            Region region = regionArray[random.nextInt(regionArray.length)];
            if (region == null) {
                continue;
            }
            int x = (region.id >> 8) * 64 + random.nextInt(64);
            int y = (region.id & 0xff) * 64 + random.nextInt(64);
            if (x >= 0 && x <= 16383 && y >= 0 && y <= 16383
                    && (region.getClip(x, y, plane) & 0x200000) == 0) {
                return new int[] {x, y};
            }
        }
        return null;
    }

    public static Region getRegion(int x, int y) {
        int regionX = x >> 3;
        int regionY = y >> 3;
        int regionId = (regionX / 8 << 8) + regionY / 8;
        Region r = get(regionId);
        if (r != null) {
            return r;
        }
        return null;
    }

    public static boolean hasRegionAt(int x, int y) {
        return getRegion(x, y) != null;
    }

    public static void writeMapRegionPacket(Player player, stream output) {
        Region2.Template template = Region2.getActiveTemplate(player);
        if (template != null) {
            Region2.writeMapRegionPacket(output, player.mapRegionX, player.mapRegionY, template);
            return;
        }
        output.createFrame(73);
        output.writeWordA(player.mapRegionX + 6);
        output.writeWord(player.mapRegionY + 6);
    }

    public static Optional<WorldObject2> getWorldObject(int id, int x, int y, int height) {
        Region region = getRegion(x, y);
        if (region == null) {
            return Optional.empty();
        }
        Collection<WorldObject2> regionObjects = worldObjects.get(region.id);
        if (regionObjects == null) {
            return Optional.empty();
        }
        Optional<WorldObject2> exists = regionObjects.stream()
                .filter(object -> object.id == id && object.x == x && object.y == y && object.height == height)
                .findFirst();
        return exists;
    }
    public static void addWorldObject(int id, int x, int y, int height, int face) {
        addWorldObject(id, x, y, height, 10, face);
    }

    public static void addWorldObject(int id, int x, int y, int height, int type, int face) {
        Region region = getRegion(x, y);
        if (region == null) return;

        addObject(id, x, y, height, type, face);
        int regionId = region.id;
        List<WorldObject2> objects = worldObjects.computeIfAbsent(regionId, k -> new ArrayList<>());

        // Only add if it doesn't already exist
        boolean exists = objects.stream()
                .anyMatch(o -> o != null && o.getId() == id && o.getX() == x && o.getY() == y && o.getHeight() == height);
        if (!exists) {
            objects.add(new WorldObject2(id, x, y, height, type, face));
        }
    }
    public static boolean blockedNorth(int x, int y, int z) {
    	return (getClipping(x, y + 1, z) & 0x1280120) != 0;
    }
    public static boolean blockedEast(int x, int y, int z) {
    	return (getClipping(x + 1, y, z) & 0x1280180) != 0;
    }
    public static boolean blockedSouth(int x, int y, int z) {
    	return (getClipping(x, y - 1, z) & 0x1280102) != 0;
    }
    public static boolean blockedWest(int x, int y, int z) {
    	return (getClipping(x - 1, y, z) & 0x1280108) != 0;
    }
    public static boolean blockedNorthEast(int x, int y, int z) {
    	return (getClipping(x + 1, y + 1, z) & 0x12801e0) != 0;
    }
    public static boolean blockedNorthWest(int x, int y, int z) {
    	return (getClipping(x - 1, y + 1, z) & 0x1280138) != 0;
    }
    public static boolean blockedSouthEast(int x, int y, int z) {
    	return (getClipping(x + 1, y - 1, z) & 0x1280183) != 0;
    }
    public static boolean blockedSouthWest(int x, int y, int z) {
    	return (getClipping(x - 1, y - 1, z) & 0x128010e) != 0;
    }

    public static boolean isMovementBlocked(Player player, int x, int y, int moveX, int moveY, int z) {
        if (moveX == 1 && moveY == 0) return (getClipping(player, x + 1, y, z) & 0x1280180) != 0;
        if (moveX == -1 && moveY == 0) return (getClipping(player, x - 1, y, z) & 0x1280108) != 0;
        if (moveX == 0 && moveY == 1) return (getClipping(player, x, y + 1, z) & 0x1280120) != 0;
        if (moveX == 0 && moveY == -1) return (getClipping(player, x, y - 1, z) & 0x1280102) != 0;
        if (moveX == 1 && moveY == 1) {
            return (getClipping(player, x + 1, y + 1, z) & 0x12801e0) != 0
                    || (getClipping(player, x + 1, y, z) & 0x1280180) != 0
                    || (getClipping(player, x, y + 1, z) & 0x1280120) != 0;
        }
        if (moveX == -1 && moveY == 1) {
            return (getClipping(player, x - 1, y + 1, z) & 0x1280138) != 0
                    || (getClipping(player, x - 1, y, z) & 0x1280108) != 0
                    || (getClipping(player, x, y + 1, z) & 0x1280120) != 0;
        }
        if (moveX == 1 && moveY == -1) {
            return (getClipping(player, x + 1, y - 1, z) & 0x1280183) != 0
                    || (getClipping(player, x + 1, y, z) & 0x1280180) != 0
                    || (getClipping(player, x, y - 1, z) & 0x1280102) != 0;
        }
        if (moveX == -1 && moveY == -1) {
            return (getClipping(player, x - 1, y - 1, z) & 0x128010e) != 0
                    || (getClipping(player, x - 1, y, z) & 0x1280108) != 0
                    || (getClipping(player, x, y - 1, z) & 0x1280102) != 0;
        }
        return false;
    }

    private static Region[] regionArray;
    private int id;
    private int[][][] clips = new int[4][][];
	private boolean members = false;
    @Getter
    public static class RegionData {
        private final int regionHash;
        private final int landscape;
        private final int objects;

        public RegionData(int regionHash, int landscape, int objects) {
            this.regionHash = regionHash;
            this.landscape = landscape;
            this.objects = objects;
        }

        public int getLandscape () {
            return landscape;
        }

        public int getObjects () {
            return objects;
        }

        public int getRegionHash () {
            return regionHash;
        }
    }

    public Region(int id, boolean members) {
        this.id = id;
		this.members = members;
    }
 
    public int id() {
        return id;
    }
	
	public boolean members()
	{
		return members;
	}
 
	public static boolean isMembers(int x, int y, int height)
	{
		if(x >= 3272 && x <= 3320 && y >= 2752 && y <= 2809)
			return false;
		if(x >= 2640 && x <= 2677 && y >= 2638 && y <= 2679)
			return false;
		int regionX = x >> 3;
        int regionY = y >> 3;
        int regionId = ((regionX / 8) << 8) + (regionY / 8);
        for (Region r : regionArray) {
            if (r.id() == regionId) {
                return r.members();
            }
        }
		return false;
	}
    private static void addClipping(int x, int y, int height, int shift) {
        int regionX = x >> 3;
        int regionY = y >> 3;
        int regionId = ((regionX / 8) << 8) + (regionY / 8);
        for (Region r : regionArray) {
            if (r.id == regionId) {
                r.addClip(x, y, height, shift);
                break;
            }
        }
    }

    private static void addClippingForVariableObject(int x, int y, int height, int type, int direction, boolean flag) {
        if (type == 0) {
            if (direction == 0) {
                addClipping(x, y, height, 128);
                addClipping(x - 1, y, height, 8);
            } else if (direction == 1) {
                addClipping(x, y, height, 2);
                addClipping(x, y + 1, height, 32);
            } else if (direction == 2) {
                addClipping(x, y, height, 8);
                addClipping(x + 1, y, height, 128);
            } else if (direction == 3) {
                addClipping(x, y, height, 32);
                addClipping(x, y - 1, height, 2);
            }
        } else if (type == 1 || type == 3) {
            if (direction == 0) {
                addClipping(x, y, height, 1);
                addClipping(x - 1, y, height, 16);
            } else if (direction == 1) {
                addClipping(x, y, height, 4);
                addClipping(x + 1, y + 1, height, 64);
            } else if (direction == 2) {
                addClipping(x, y, height, 16);
                addClipping(x + 1, y - 1, height, 1);
            } else if (direction == 3) {
                addClipping(x, y, height, 64);
                addClipping(x - 1, y - 1, height, 4);
            }
        } else if (type == 2) {
            if (direction == 0) {
                addClipping(x, y, height, 130);
                addClipping(x - 1, y, height, 8);
                addClipping(x, y + 1, height, 32);
            } else if (direction == 1) {
                addClipping(x, y, height, 10);
                addClipping(x, y + 1, height, 32);
                addClipping(x + 1, y, height, 128);
            } else if (direction == 2) {
                addClipping(x, y, height, 40);
                addClipping(x + 1, y, height, 128);
                addClipping(x, y - 1, height, 2);
            } else if (direction == 3) {
                addClipping(x, y, height, 160);
                addClipping(x, y - 1, height, 2);
                addClipping(x - 1, y, height, 8);
            }
        }
        if (flag) {
            if (type == 0) {
                if (direction == 0) {
                    addClipping(x, y, height, 65536);
                    addClipping(x - 1, y, height, 4096);
                } else if (direction == 1) {
                    addClipping(x, y, height, 1024);
                    addClipping(x, y + 1, height, 16384);
                } else if (direction == 2) {
                    addClipping(x, y, height, 4096);
                    addClipping(x + 1, y, height, 65536);
                } else if (direction == 3) {
                    addClipping(x, y, height, 16384);
                    addClipping(x, y - 1, height, 1024);
                }
            }
            if (type == 1 || type == 3) {
                if (direction == 0) {
                    addClipping(x, y, height, 512);
                    addClipping(x - 1, y + 1, height, 8192);
                } else if (direction == 1) {
                    addClipping(x, y, height, 2048);
                    addClipping(x + 1, y + 1, height, 32768);
                } else if (direction == 2) {
                    addClipping(x, y, height, 8192);
                    addClipping(x + 1, y + 1, height, 512);
                } else if (direction == 3) {
                    addClipping(x, y, height, 32768);
                    addClipping(x - 1, y - 1, height, 2048);
                }
            } else if (type == 2) {
                if (direction == 0) {
                    addClipping(x, y, height, 66560);
                    addClipping(x - 1, y, height, 4096);
                    addClipping(x, y + 1, height, 16384);
                } else if (direction == 1) {
                    addClipping(x, y, height, 5120);
                    addClipping(x, y + 1, height, 16384);
                    addClipping(x + 1, y, height, 65536);
                } else if (direction == 2) {
                    addClipping(x, y, height, 20480);
                    addClipping(x + 1, y, height, 65536);
                    addClipping(x, y - 1, height, 1024);
                } else if (direction == 3) {
                    addClipping(x, y, height, 81920);
                    addClipping(x, y - 1, height, 1024);
                    addClipping(x - 1, y, height, 4096);
                }
            }
        }
    }
    public void setClipToZero(int x, int y, int height) {
        height = height % 4;
        int regionAbsX = (id >> 8) * 64;
        int regionAbsY = (id & 255) * 64;
        if (clips[height] == null) {
            clips[height] = new int[64][64];
        }
        clips[height][x - regionAbsX][y - regionAbsY] = 0;
    }
    private static void addClippingForSolidObject(int x, int y, int height, int xLength, int yLength, boolean flag) {
        int clipping = 256;
        if (flag) {
            clipping += 0x20000;
        }
        for (int i = x; i < x + xLength; i++) {
            for (int i2 = y; i2 < y + yLength; i2++) {
                addClipping(i, i2, height, clipping);
            }
        }
    }
 
    public static void addObject(int objectId, int x, int y, int height, int type, int direction) {
        ObjectDef def = ObjectDef.getObjectDef(objectId);
        if (def == null) {
            return;
        }
        int xLength;
        int yLength;
        if (direction != 1 && direction != 3) {
            xLength = def.xLength();
            yLength = def.yLength();
        } else {
            xLength = def.yLength();
            yLength = def.xLength();
        }
        if (!def.aBoolean767()) {
            return;
        }
        if (xLength > 1 || yLength > 1) {
            addClippingForSolidObject(x, y, height, xLength, yLength, def.solid());
        } else if (type == 22) {
            if (def.hasActions()) {
                addClipping(x, y, height, 0x200000);
            }
        } else if (type >= 9) {
            addClippingForSolidObject(x, y, height, xLength, yLength, def.solid());
        } else if (type >= 0 && type <= 3) {
            addClippingForVariableObject(x, y, height, type, direction, def.solid());
        }
    }
 
    public static int getClipping(int x, int y, int height) {
		if(height > 3)
			height = 0;
        int regionX = x >> 3;
        int regionY = y >> 3;
        int regionId = ((regionX / 8) << 8) + (regionY / 8);
        Region r = get(regionId);
        if (r != null) {
                return r.getClip(x, y, height);
        }
        return 0;
    }

    public static int getClipping(Player player, int x, int y, int height) {
        return Region2.getClipping(player, x, y, height);
    }

    public static boolean getClipping(int x, int y, int height, int moveTypeX, int moveTypeY)
    {
		try {
		if(height > 3)
			height = 0;
		int checkX = (x + moveTypeX);
		int checkY = (y + moveTypeY);
		if(moveTypeX == -1 && moveTypeY == 0)
			return (getClipping(x, y, height) & 0x1280108) == 0;
		else	
		if(moveTypeX == 1 && moveTypeY == 0)
			return (getClipping(x, y, height) & 0x1280180) == 0;
		else
		if(moveTypeX == 0 && moveTypeY == -1)
			return (getClipping(x, y, height) & 0x1280102) == 0;
		else
		if(moveTypeX == 0 && moveTypeY == 1)
			return (getClipping(x, y, height) & 0x1280120) == 0;
		else
		if(moveTypeX == -1 && moveTypeY == -1)
			return ((getClipping(x, y, height) & 0x128010e) == 0 && (getClipping(checkX - 1, checkY, height) & 0x1280108) == 0 && (getClipping(checkX - 1, checkY, height) & 0x1280102) == 0);
		else
		if(moveTypeX == 1 && moveTypeY == -1)
			return ((getClipping(x, y, height) & 0x1280183) == 0 && (getClipping(checkX + 1, checkY, height) & 0x1280180) == 0 && (getClipping(checkX, checkY - 1, height) & 0x1280102) == 0);
		else
		if(moveTypeX == -1 && moveTypeY == 1)
			return ((getClipping(x, y, height) & 0x1280138) == 0 && (getClipping(checkX - 1, checkY, height) & 0x1280108) == 0 && (getClipping(checkX, checkY + 1, height) & 0x1280120) == 0);
		else
		if(moveTypeX == 1 && moveTypeY == 1)
			return ((getClipping(x, y, height) & 0x12801e0) == 0 && (getClipping(checkX + 1, checkY, height) & 0x1280180) == 0 && (getClipping(checkX, checkY + 1, height) & 0x1280120) == 0);
		else
		{
			System.out.println("[FATAL ERROR]: At getClipping: "+x+", "+y+", "+height+", "+moveTypeX+", "+moveTypeY);
			return false;
		}
		} catch (Exception e) { return true; }
    }

    public static void load() {
    	try {
		File f = new File("./Data/world/map_index");
		byte[] buffer = new byte[(int) f.length()];
		DataInputStream dis = new DataInputStream(new FileInputStream(f));
		dis.readFully(buffer);
		dis.close();
        ByteStream in = new ByteStream(buffer);
        int size = in.length() / 7;
        int[] regionIds = new int[size];
        int[] mapGroundFileIds = new int[size];
        int[] mapObjectsFileIds = new int[size];
		boolean[] isMembers = new boolean[size];
            regionArray = new Region[size];
            RegionData[] data = new RegionData[size];

            for (int i = 0; i < size; i++) {
                regionIds[i] = in.getUShort();
                mapGroundFileIds[i] = in.getUShort();
                mapObjectsFileIds[i] = in.getUShort();
            isMembers[i] = in.getUByte() == 0;
                Region region = new Region(regionIds[i], isMembers[i]);

                regionArray[i] = region;
                data[i] = new RegionData(regionIds[i], mapGroundFileIds[i], mapObjectsFileIds[i]);

        }

            init();

            Arrays.stream(data).forEach(Region::loadMap);

            System.out.println("Loaded" + size + " region maps.");
            Region.addWorldObjects(List.of(EXISTANT_OBJECTS)); // batch insert
            System.out.println("[Region] Configuration has been loaded...");
    	} catch (Exception e) {
    		e.printStackTrace();
    	}
    }
    public static void addWorldObjects(Collection<WorldObject2> objects) {
        Map<Integer, Set<String>> regionKeys = new HashMap<>();

        for (WorldObject2 obj : objects) {
            Region region = getRegion(obj.getX(), obj.getY());
            if (region == null) continue;

            int regionId = region.id;
            Set<String> keys = regionKeys.computeIfAbsent(regionId, k -> new HashSet<>());
            String key = obj.getId() + "," + obj.getX() + "," + obj.getY() + "," + obj.getHeight();

            if (!keys.contains(key)) {
                addWorldObject(obj.getId(), obj.getX(), obj.getY(), obj.getHeight(), obj.getType(), obj.getFace());
                keys.add(key);
            }
        }
    }
    public static boolean canSeeObject(int startX, int startY,
                                       int objectX, int objectY,
                                       int sizeX, int sizeY,
                                       int height) {

        for (int x = objectX; x < objectX + sizeX; x++) {
            for (int y = objectY; y < objectY + sizeY; y++) {

                // ADD "soft fallback" instead of strict LOS
                if (hasSoftLineOfSight(startX, startY, x, y, height)) {
                    return true;
                }
            }
        }

        return false;
    }
    private static boolean hasLineOfSight(int startX, int startY,
                                          int endX, int endY,
                                          int z) {

        int dx = Math.abs(endX - startX);
        int dy = Math.abs(endY - startY);

        int sx = startX < endX ? 1 : -1;
        int sy = startY < endY ? 1 : -1;

        int x = startX;
        int y = startY;

        int err;

        if (dx > dy) {
            err = dx / 2;

            while (x != endX) {

                int nextX = x + sx;
                int nextY = y;

                err -= dy;

                if (err < 0) {
                    nextY += sy;
                    err += dx;
                }

                int fromX = x;
                int fromY = y;
                int toX = nextX;
                int toY = nextY;

                int stepX = toX - fromX;
                int stepY = toY - fromY;

                if (isBlocked(fromX, fromY, stepX, stepY, z)) {
                    return false;
                }
// Handle diagonal "corner clipping" (stairs / 2x2 fix)
                if (stepX != 0 && stepY != 0) {

                    if (isBlocked(fromX, fromY, stepX, 0, z) &&
                            isBlocked(fromX, fromY, 0, stepY, z)) {
                        return false;
                    }
                }
                x = nextX;
                y = nextY;
            }

        } else {
            err = dy / 2;

            while (y != endY) {

                int nextX = x;
                int nextY = y + sy;

                err -= dx;

                if (err < 0) {
                    nextX += sx;
                    err += dy;
                }

                int fromX = x;
                int fromY = y;
                int toX = nextX;
                int toY = nextY;

                int stepX = toX - fromX;
                int stepY = toY - fromY;

                if (isBlocked(fromX, fromY, stepX, stepY, z)) {
                    return false;
                }
                // Handle diagonal "corner clipping" (stairs / 2x2 fix)
                if (stepX != 0 && stepY != 0) {

                    if (isBlocked(fromX, fromY, stepX, 0, z) &&
                            isBlocked(fromX, fromY, 0, stepY, z)) {
                        return false;
                    }
                }
                x = nextX;
                y = nextY;
            }
        }

        return true;
    }
    private static boolean hasSoftLineOfSight(int startX, int startY,
                                              int endX, int endY,
                                              int z) {

        int dx = Math.abs(endX - startX);
        int dy = Math.abs(endY - startY);

        int sx = startX < endX ? 1 : -1;
        int sy = startY < endY ? 1 : -1;

        int x = startX;
        int y = startY;

        int err = dx - dy;

        while (true) {

            // IMPORTANT: only fail on HARD block, not diagonal logic
            if (x == endX && y == endY) return true;

            if (isHardBlock(x, y, sx, sy, z)) {
                return false;
            }

            int e2 = 2 * err;

            if (e2 > -dy) {
                err -= dy;
                x += sx;
            }

            if (e2 < dx) {
                err += dx;
                y += sy;
            }
        }
    }
    private static boolean isHardBlock(int x, int y, int moveX, int moveY, int z) {

        // same logic as isBlocked BUT WITHOUT diagonal over-rejection rules
        return isBlocked(x, y, moveX, moveY, z);
    }
    private static boolean isBlocked(int x, int y, int moveX, int moveY, int z) {

        if (moveX == 1 && moveY == 0) return blockedEast(x, y, z);
        if (moveX == -1 && moveY == 0) return blockedWest(x, y, z);
        if (moveX == 0 && moveY == 1) return blockedNorth(x, y, z);
        if (moveX == 0 && moveY == -1) return blockedSouth(x, y, z);

        if (moveX == 1 && moveY == 1) return blockedNorthEast(x, y, z);
        if (moveX == -1 && moveY == 1) return blockedNorthWest(x, y, z);
        if (moveX == 1 && moveY == -1) return blockedSouthEast(x, y, z);
        if (moveX == -1 && moveY == -1) return blockedSouthWest(x, y, z);

        return false;
    }
    public static boolean isWorldObject(int id, int x, int y, int height) {
        Region region = getRegion(x, y);
        if (region == null) {
            return true;
        }
        Collection<WorldObject2> regionObjects = worldObjects.get(region.id);
        if (regionObjects == null) {
            return true;
        }
        Optional<WorldObject2> exists = regionObjects.stream()
                .filter(object -> object.id == id && object.x == x && object.y == y && object.height == height)
                .findFirst();
        return exists.isPresent();
    }
    private static void loadMap(RegionData regionData) {
        try {
            byte[] file1 = getBuffer(new File("./Data/world/map/" + regionData.getObjects() + ".Gz"));
            byte[] file2 = getBuffer(new File("./Data/world/map/" + regionData.getLandscape() + ".Gz"));

            if (file1 == null || file2 == null) {
                return;
            }

            loadMaps(regionData.getRegionHash(),
                    new ByteStream(file1),
                    new ByteStream(file2));


        } catch (Exception e) {
            System.out.println("[MAP ERROR] Region: " + regionData.getRegionHash()
                    + ", objectFile: " + regionData.getObjects()
                    + ", floorFile: " + regionData.getLandscape());
            e.printStackTrace();
        }
    }
    private static void loadMaps(int regionId, ByteStream str1, ByteStream str2) {
        int absX = (regionId >> 8) * 64;
        int absY = (regionId & 0xff) * 64;
        int[][][] someArray = new int[4][64][64];
        for (int i = 0; i < 4; i++) {
            for (int i2 = 0; i2 < 64; i2++) {
                for (int i3 = 0; i3 < 64; i3++) {
                    while (true) {
                        int v = str2.getUByte();
                        if (v == 0) {
                            break;
                        } else if (v == 1) {
                            str2.skip(1);
                            break;
                        } else if (v <= 49) {
                            str2.skip(1);
                        } else if (v <= 81) {
                            someArray[i][i2][i3] = v - 49;
                        }
                    }
                }
            }
        }
        for (int i = 0; i < 4; i++) {
            for (int i2 = 0; i2 < 64; i2++) {
                for (int i3 = 0; i3 < 64; i3++) {
                    if ((someArray[i][i2][i3] & 1) == 1) {
                        int height = i;
                        if ((someArray[1][i2][i3] & 2) == 2) {
                            height--;
                        }
                        if (height >= 0 && height <= 3) {
                            addClipping(absX + i2, absY + i3, height, 0x200000);
                        }
                    }
                }
            }
        }
        int objectId = -1;
        while (true) {
            int var9 = str1.method422();
            if(var9 == 0) {
                return;
            }

            objectId += var9;
            int location = 0;
            while (true) {
                int var11 = str1.method422();
                if(var11 == 0) {
                    break;
                }

                location += var11 - 1;
                int localX = (location >> 6 & 0x3f);
                int localY = (location & 0x3f);
                int height = location >> 12;
                int objectData = str1.getUByte();
                int type = objectData >> 2;
                int direction = objectData & 0x3;
                if (localX < 0 || localX >= 64 || localY < 0 || localY >= 64) {
                    continue;
                }
                if ((someArray[1][localX][localY] & 2) == 2) {
                    height--;
                }
                if (height >= 0 && height <= 3) {
                    int x = absX + localX;
                    int y = absY + localY;
                    Region region = getRegion(x, y);
                    region.addWorldObject(objectId, x, y, height, type, direction);
                }
            }
        }
    }

    public static byte[] getBuffer(File f) throws Exception
    {
	if(!f.exists())
		return null;
	byte[] buffer = new byte[(int) f.length()];
	DataInputStream dis = new DataInputStream(new FileInputStream(f));
	dis.readFully(buffer);
	dis.close();
	byte[] gzipInputBuffer = new byte[999999];
	int bufferlength = 0;
	GZIPInputStream gzip = new GZIPInputStream(new ByteArrayInputStream(buffer));
	do {
		if(bufferlength == gzipInputBuffer.length)
		{
			System.out.println("Error inflating data.\nGZIP buffer overflow.");
			break;
		}
		int readByte = gzip.read(gzipInputBuffer, bufferlength, gzipInputBuffer.length - bufferlength);
		if(readByte == -1)
			break;
		bufferlength += readByte;
	} while(true);
	byte[] inflated = new byte[bufferlength];
	System.arraycopy(gzipInputBuffer, 0, inflated, 0, bufferlength);
	buffer = inflated;
	if(buffer.length < 10)
		return null;
	return buffer;
    }
    public static boolean isOccupiedByFullBlockNpc(int x, int y, int z) {
        return (getClipping(x, y, z) & FULL_NPC_TILE_FLAG) != 0;
    }
    public static boolean isTileBlockedByObject(int x, int y, int height) {

        if (height > 3) {
            height = 0;
        }

        int clipping = Region.getClipping(x, y, height);

        /*
         * 0x200000
         * = solid object / blocked tile
         *
         * This matches your Region clipping system.
         */
        return (clipping & 0x200000) != 0;
    }

    public static boolean isTileBlockedByObject(Player player, int x, int y, int height) {
        if (height > 3) {
            height = 0;
        }
        return (getClipping(player, x, y, height) & 0x200000) != 0;
    }
}